package com.ecommerce.model;

import lombok.Data;

@Data
public class BankDetails {

    private String accountNumber;
    private String ifscCode;
    private String accountHolderName;
}
