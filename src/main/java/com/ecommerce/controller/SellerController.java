package com.ecommerce.controller;

import com.ecommerce.config.JwtProvider;
import com.ecommerce.domain.AccountStatus;
import com.ecommerce.exception.SellerException;
import com.ecommerce.model.Seller;
import com.ecommerce.model.SellerReport;
import com.ecommerce.model.VarificationCode;
import com.ecommerce.repository.VarificatioCodeRepository;
import com.ecommerce.request.LoginOtpRequest;
import com.ecommerce.request.LoginRequest;
import com.ecommerce.response.ApiResponse;
import com.ecommerce.response.AuthResponse;
import com.ecommerce.service.AuthService;
import com.ecommerce.service.EmailService;
import com.ecommerce.service.SellerReportService;
import com.ecommerce.service.SellerService;
import com.ecommerce.util.OtpUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sellers")
@RequiredArgsConstructor

public class SellerController {

    private final AuthService authService;
    private final VarificatioCodeRepository varificatioCodeRepository;
    private final SellerService sellerService;
    private final EmailService emailService;
    private final JwtProvider jwtProvider;
    private final SellerReportService sellerReportService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginSeller(@RequestBody LoginRequest req) throws Exception {

        String email = req.getEmail();
        req.setEmail("seller_" + email);
        AuthResponse res = authService.signing(req);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/sent/login-signup-otp")
    public ResponseEntity<ApiResponse> sentOtpHandler(@RequestBody LoginOtpRequest req
    ) throws Exception {

        authService.sendLoginOtp(req.getEmail(), req.getRole());

        ApiResponse res = new ApiResponse();
        res.setMessage("Otp sent successfully");

        return ResponseEntity.ok(res);
    }

    @PatchMapping("/varify/{otp}")
    public ResponseEntity<Seller> varifySellerEmail(@PathVariable String otp) throws Exception {
        VarificationCode varificationCode = varificatioCodeRepository.findByOtp(otp);

        if (varificationCode == null || !varificationCode.getOtp().equals(otp)) {
            throw new Exception("Wrong otp.");
        }
        Seller seller = sellerService.varifyEmail(varificationCode.getEmail(), otp);
        return ResponseEntity.ok(seller);
    }

    @PostMapping("/")
    public ResponseEntity<Seller> createSeller(@RequestBody Seller seller) throws Exception {
        Seller savedSeller = sellerService.createSeller(seller);

        String otp = OtpUtil.generatedOtp();

        VarificationCode varificationCode = new VarificationCode();
        varificationCode.setOtp(otp);
        varificationCode.setEmail(seller.getEmail());
        varificatioCodeRepository.save(varificationCode);

        String subject = "Online Bazaar Varification Code.";
        String text = "Welcome to Online Bazaar, varify your account using this link ";
        String frontend_url = "http://localhost:3000/verify-seller";
        emailService.sendVarificationOtpEmail(seller.getEmail(), varificationCode.getOtp(), subject, text + frontend_url);

        return ResponseEntity.ok(savedSeller);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seller> getSellerById(@PathVariable Long id) throws SellerException {
        Seller seller = sellerService.getSellerById(id);
        return ResponseEntity.ok(seller);
    }

    @GetMapping("/profile")
    public ResponseEntity<Seller> getSellerByJwt(
            @RequestHeader("Authorization") String jwt
    ) throws Exception {
        Seller seller = sellerService.getSellerProfile(jwt);
        return ResponseEntity.ok(seller);
    }

    @GetMapping("/report")
    public ResponseEntity<SellerReport> getSellerReport(
            @RequestHeader("Authorization") String jwt) throws Exception {
        Seller seller = sellerService.getSellerProfile(jwt);
        SellerReport report = sellerReportService.getSellerReport(seller);
        return new ResponseEntity<>(report, HttpStatus.OK);
    }

    @GetMapping("")
    public ResponseEntity<List<Seller>> getAllSellers(
            @RequestParam(required = false) AccountStatus status
    ) {
        System.out.println("status---" + status);
        List<Seller> sellers = sellerService.getAllSellers(status);
        return ResponseEntity.ok(sellers);
    }

    @PatchMapping("")
    public ResponseEntity<Seller> updateSeller(@RequestHeader("Authorization") String jwt,
                                               @RequestBody Seller seller) throws Exception {
        Seller profile = sellerService.getSellerProfile(jwt);
        Seller updatedSeller = sellerService.updateSeller(profile.getId(), seller);
        return ResponseEntity.ok(updatedSeller);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeller(@PathVariable Long id) throws Exception {
        sellerService.deleteSeller(id);
        return ResponseEntity.noContent().build();
    }

}


