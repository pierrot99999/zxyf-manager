package com.example.hello.controller;

import com.example.hello.common.Result;
import com.example.hello.dto.ClassCreateRequest;
import com.example.hello.dto.ClassUpdateRequest;
import com.example.hello.service.ClassService;
import com.example.hello.vo.ClassPageData;
import com.example.hello.vo.ClassVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassController {

    private final ClassService classService;

    /** 1.2 分页条件查询 — 需放在 /{id} 之前 */
    @GetMapping("/page")
    public Result<ClassPageData> page(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String teacherName,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(classService.page(name, teacherName, status, page, pageSize));
    }

    /** 1.1 查询全部 */
    @GetMapping
    public Result<List<ClassVO>> listAll() {
        return Result.success(classService.listAll());
    }

    /** 1.3 根据 ID 查询 */
    @GetMapping("/{id}")
    public Result<ClassVO> getById(@PathVariable Integer id) {
        return Result.success(classService.getById(id));
    }

    /** 1.4 新增 */
    @PostMapping
    public Result<Void> add(@RequestBody ClassCreateRequest request) {
        classService.add(request);
        return Result.success();
    }

    /** 1.5 修改 */
    @PutMapping
    public Result<Void> update(@RequestBody ClassUpdateRequest request) {
        classService.update(request);
        return Result.success();
    }

    /** 1.6 删除 */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        classService.deleteById(id);
        return Result.success();
    }
}
