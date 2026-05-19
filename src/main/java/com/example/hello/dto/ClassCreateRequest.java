package com.example.hello.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * POST /classes 请求体
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClassCreateRequest {

    private String name;
    private Integer classroom;
    private String teacherName;

    @JsonProperty("start_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonProperty("end_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    /** 默认 0 */
    private Integer status;
}
