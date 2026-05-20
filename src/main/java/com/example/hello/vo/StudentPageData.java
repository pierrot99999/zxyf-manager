package com.example.hello.vo;

import java.util.List;

public record StudentPageData(long total, List<StudentVO> rows) {
}
