package com.example.hello.service;

import com.example.hello.dto.StudentCreateRequest;
import com.example.hello.dto.StudentUpdateRequest;
import com.example.hello.vo.StudentPageData;
import com.example.hello.vo.StudentVO;

import java.util.List;

public interface StudentService {

    List<StudentVO> listAll();

    StudentPageData page(String stuName, String stuNo, Integer gender, Integer education,
                         Integer classId, String className, String teacherName,
                         int page, int pageSize);

    StudentVO getById(Integer id);

    void add(StudentCreateRequest request);

    void update(StudentUpdateRequest request);

    void deleteById(Integer id);
}
