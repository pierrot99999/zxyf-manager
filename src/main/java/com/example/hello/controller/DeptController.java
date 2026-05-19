package com.example.hello.controller;

import com.example.hello.common.Result;
import com.example.hello.entity.Dept;
import com.example.hello.service.DeptService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门管理控制器
 * 实现5个接口：列表查询、删除、添加、根据ID查询、修改
 */
@RestController
@RequestMapping("/depts")
@RequiredArgsConstructor
public class DeptController {

    private final DeptService deptService;

    /**
     * 3.1 部门列表查询
     * GET /depts
     */
    @GetMapping
    public Result<List<Dept>> list() {
        return Result.success(deptService.list());
    }

    /**
     * 3.2 删除部门
     * DELETE /depts/{id}
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        deptService.delete(id);
        return Result.success();
    }

    /**
     * 3.3 添加部门
     * POST /depts
     */
    @PostMapping
    public Result<Void> add(@RequestBody Dept dept) {
        deptService.add(dept);
        return Result.success();
    }

    /**
     * 3.4 根据ID查询
     * GET /depts/{id}
     */
    @GetMapping("/{id}")
    public Result<Dept> getById(@PathVariable Integer id) {
        Dept dept = deptService.getById(id)
                .orElseThrow(() -> new RuntimeException("部门不存在: " + id));
        return Result.success(dept);
    }

    /**
     * 3.5 修改部门
     * PUT /depts
     */
    @PutMapping
    public Result<Void> update(@RequestBody Dept dept) {
        deptService.update(dept);
        return Result.success();
    }
}
