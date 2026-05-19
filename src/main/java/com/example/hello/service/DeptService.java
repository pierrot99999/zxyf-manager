package com.example.hello.service;

import com.example.hello.entity.Dept;

import java.util.List;
import java.util.Optional;

/**
 * 部门服务接口
 */
public interface DeptService {

    /**
     * 查询所有部门
     * @return 部门列表
     */
    List<Dept> list();

    /**
     * 根据ID查询部门
     * @param id 部门ID
     * @return Optional包装的部门对象
     */
    Optional<Dept> getById(Integer id);

    /**
     * 添加部门
     * @param dept 部门对象
     * @return 添加后的部门（包含ID）
     */
    Dept add(Dept dept);

    /**
     * 更新部门
     * @param dept 部门对象
     * @return 更新后的部门
     */
    Dept update(Dept dept);

    /**
     * 删除部门
     * @param id 部门ID
     */
    void delete(Integer id);
}
