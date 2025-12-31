package com.ecommerce.controller;

import com.ecommerce.model.Deal;
import com.ecommerce.response.ApiResponse;
import com.ecommerce.service.DealService;
import com.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/deals")
public class DealController {

    private final DealService dealService;
    private final UserService userService;

    @PostMapping("")
    public ResponseEntity<Deal> createDeals(
            @RequestBody Deal deals
    ) throws Exception {
        Deal createdDeal = dealService.createDeal(deals);
        return new ResponseEntity<>(createdDeal, HttpStatus.ACCEPTED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Deal> updateDeal(
            @PathVariable Long id,
            @RequestBody Deal deal
    ) throws Exception {
        Deal updatedDeal = dealService.updateDeal(deal, id);
        return ResponseEntity.ok(updatedDeal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteDeal(
            @PathVariable Long id) throws Exception {
        dealService.deleteDeal(id);

        ApiResponse res = new ApiResponse();
        res.setMessage("Deal deleted Successfully");
        return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
    }
}
