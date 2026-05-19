package com.example.hello.service.impl;

import com.example.hello.entity.Dept;
import com.example.hello.mapper.DeptMapper;
import com.example.hello.service.DeptService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * 部门服务实现类
 */
@Service
@RequiredArgsConstructor
public class DeptServiceImpl implements DeptService {

    private final DeptMapper deptMapper;

    @Override
    public List<Dept> list() {
        return deptMapper.findAll();
    }

    @Override
    public Optional<Dept> getById(Integer id) {
        Objects.requireNonNull(id, "部门ID不能为空");
        return deptMapper.findById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Dept add(Dept dept) {
        Objects.requireNonNull(dept, "部门信息不能为空");
        Objects.requireNonNull(dept.getName(), "部门名称不能为空");

        if (deptMapper.countByName(dept.getName()) > 0) {
            throw new RuntimeException("部门名称已存在: " + dept.getName());
        }

        deptMapper.insert(dept);
        return dept;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Dept update(Dept dept) {
        Objects.requireNonNull(dept, "部门信息不能为空");
        Objects.requireNonNull(dept.getId(), "部门ID不能为空");
        Objects.requireNonNull(dept.getName(), "部门名称不能为空");

        Dept existing = deptMapper.findById(dept.getId())
                .orElseThrow(() -> new RuntimeException("部门不存在: " + dept.getId()));

        if (deptMapper.countByNameExcludeId(dept.getName(), dept.getId()) > 0) {
            throw new RuntimeException("部门名称已存在: " + dept.getName());
        }

        deptMapper.update(dept);
        return deptMapper.findById(dept.getId()).orElse(existing);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Integer id) {
        Objects.requireNonNull(id, "部门ID不能为空");

        deptMapper.findById(id)
                .orElseThrow(() -> new RuntimeException("部门不存在: " + id));

        deptMapper.deleteById(id);
    }
}
