package com.example.hello.controller;

import com.example.hello.common.Result;
import com.example.hello.entity.Emp;
import com.example.hello.service.EmpService;
import com.example.hello.vo.EmpPageData;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emps")
@RequiredArgsConstructor
public class EmpController {

    private final EmpService empService;

    /**
     * 2.6 Mappings must list  /list before  /{id} so "list" is not parsed as id.
     */
    @GetMapping("/list")
    public Result<List<Emp>> listAll() {
        return Result.success(empService.listAll());
    }

    /**
     * 2.1 员工列表（分页 + 条件）
     */
    @GetMapping
    public Result<EmpPageData> page(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer gender,
            @RequestParam(required = false) String begin,
            @RequestParam(required = false) String end,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(empService.page(name, gender, begin, end, page, pageSize));
    }

    /**
     * 2.4 根据ID查询
     */
    @GetMapping("/{id}")
    public Result<Emp> getById(@PathVariable Integer id) {
        return Result.success(empService.getById(id));
    }

    /**
     * 2.3 添加员工
     */
    @PostMapping
    public Result<Void> add(@RequestBody Emp emp) {
        empService.add(emp);
        return Result.success();
    }

    /**
     * 2.5 修改员工
     */
    @PutMapping
    public Result<Void> update(@RequestBody Emp emp) {
        empService.update(emp);
        return Result.success();
    }

    /**
     * 2.2 批量删除
     */
    @DeleteMapping
    public Result<Void> delete(@RequestParam String ids) {
        empService.deleteByIds(ids);
        return Result.success();
    }
}
