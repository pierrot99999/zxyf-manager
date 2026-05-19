package com.example.hello.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 员工实体（对应 emp 表；exprList 仅用于请求/响应，非表字段）
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Emp {

    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer gender;
    private String phone;
    private Integer position;
    private Integer salary;
    private String image;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;

    private Integer deptId;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updateTime;

    /** 工作经历（非数据库列） */
    private List<EmpExpr> exprList;
}
