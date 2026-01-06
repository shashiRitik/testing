package com.digitalwork.aadharcrm.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class SubUserResponseDto {
    private String userType;    // CHILD / SENIOR / MOBILE

    //    for Retailer
    private Long retailerId;
    private String name;
    private String fatherName;
    private String dob;
    private String email;
    private String mobileNo;
    private String aadhaarNo;
    private String address;
    private String gender;

    // child specific
//    private String parentAadhaar;
//    private String selectedParent;
//    private String parentName;

    private Integer cost;
}
