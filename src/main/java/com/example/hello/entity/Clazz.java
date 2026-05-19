package com.example.hello.entity;

import lombok.Data;

import java.time.LocalDate;

/**
 * 培训班班级，对应表 {@code class}（MyBatis XML 中使用反引号转义）。
 */
@Data
public class Clazz {

    private Integer id;
    private String name;
    private Integer classroom;
    private Integer teacherId;
    private LocalDate startDate;
    private LocalDate endDate;
    /** 0-未开班，1-在读，2-已结课 */
    private Integer status;
}
