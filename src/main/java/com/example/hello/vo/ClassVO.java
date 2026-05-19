package com.example.hello.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 培训班对外 VO，日期字段序列化为接口文档要求的 snake_case。
 */
@Data
public class ClassVO {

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
