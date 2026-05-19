package com.example.hello.vo;

import java.util.List;

/** 分页结果：total + rows（JDK 16+ record） */
public record EmpPageData(long total, List<EmpListVO> rows) {
}
