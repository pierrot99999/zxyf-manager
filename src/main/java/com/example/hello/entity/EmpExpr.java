package com.example.hello.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalDate;

/**
 * 员工工作经历（对应 emp_expr 表）
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class EmpExpr {

    private Integer id;
    private Integer empId;
    private String company;
    private String position;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}
