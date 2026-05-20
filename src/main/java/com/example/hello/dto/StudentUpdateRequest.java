package com.example.hello.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class StudentUpdateRequest {

    private Integer id;

    @JsonProperty("stu_name")
    private String stuName;

    @JsonProperty("stu_no")
    private String stuNo;

    private Integer gender;
    private String phone;

    @JsonProperty("id_card")
    private String idCard;

    private Integer education;

    @JsonProperty("graduate_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate graduateDate;

    @JsonProperty("class_id")
    private Integer classId;
}
