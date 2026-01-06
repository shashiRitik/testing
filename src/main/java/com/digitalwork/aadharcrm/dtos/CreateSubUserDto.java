package com.digitalwork.aadharcrm.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
public class CreateSubUserDto {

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
    private String parentAadhaar;
    private String selectedParent;
    private String parentName;

    private List<Map<String, String>> proofs;
    private List<Map<String, String>> fingerprints;

    private Integer cost;   // sub-user creation cost (e.g. 20)
}
