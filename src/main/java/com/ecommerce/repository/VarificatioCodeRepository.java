package com.ecommerce.repository;

import com.ecommerce.model.VarificationCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VarificatioCodeRepository extends JpaRepository<VarificationCode,Long> {
    VarificationCode findByEmail(String email);
    VarificationCode findByOtp(String otp);
}
