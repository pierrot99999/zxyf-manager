package com.example.hello.service;

import com.example.hello.dto.ClassCreateRequest;
import com.example.hello.dto.ClassUpdateRequest;
import com.example.hello.vo.ClassPageData;
import com.example.hello.vo.ClassVO;

import java.util.List;

public interface ClassService {

    List<ClassVO> listAll();

    ClassPageData page(String name, String teacherName, Integer status, int page, int pageSize);

    ClassVO getById(Integer id);

    void add(ClassCreateRequest request);

    void update(ClassUpdateRequest request);

    void deleteById(Integer id);
}
