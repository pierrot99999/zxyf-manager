package com.example.hello.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * PUT /classes 请求体
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClassUpdateRequest {

    private Integer id;
    private String name;
    private Integer classroom;
    private String teacherName;

    @JsonProperty("start_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonProperty("end_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    private Integer status;
}
