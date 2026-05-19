package com.example.hello.service;

import com.example.hello.entity.Emp;
import com.example.hello.vo.EmpPageData;

import java.util.List;

public interface EmpService {

    EmpPageData page(String name, Integer gender, String begin, String end, int page, int pageSize);

    void deleteByIds(String ids);

    void add(Emp emp);

    Emp getById(Integer id);

    void update(Emp emp);

    List<Emp> listAll();
}
