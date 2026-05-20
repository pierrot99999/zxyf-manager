package com.example.hello.entity;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Student {

    private Integer id;
    private String stuName;
    private String stuNo;
    private Integer gender;
    private String phone;
    private String idCard;
    private Integer education;
    private LocalDate graduateDate;
    private Integer classId;
}
