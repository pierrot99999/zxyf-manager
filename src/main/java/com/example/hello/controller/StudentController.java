package com.example.hello.controller;

import com.example.hello.common.Result;
import com.example.hello.dto.StudentCreateRequest;
import com.example.hello.dto.StudentUpdateRequest;
import com.example.hello.service.StudentService;
import com.example.hello.vo.StudentPageData;
import com.example.hello.vo.StudentVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    /** 2.2 分页条件查询 — 放在 /{id} 之前 */
    @GetMapping("/page")
    public Result<StudentPageData> page(
            @RequestParam(value = "stu_name", required = false) String stuName,
            @RequestParam(value = "stu_no", required = false) String stuNo,
            @RequestParam(required = false) Integer gender,
            @RequestParam(required = false) Integer education,
            @RequestParam(value = "class_id", required = false) Integer classId,
            @RequestParam(required = false) String className,
            @RequestParam(required = false) String teacherName,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(studentService.page(
                stuName, stuNo, gender, education, classId, className, teacherName, page, pageSize));
    }

    /** 2.1 查询全部 */
    @GetMapping
    public Result<List<StudentVO>> listAll() {
        return Result.success(studentService.listAll());
    }

    /** 2.3 根据 ID 查询 */
    @GetMapping("/{id}")
    public Result<StudentVO> getById(@PathVariable Integer id) {
        return Result.success(studentService.getById(id));
    }

    /** 2.4 新增 */
    @PostMapping
    public Result<Void> add(@RequestBody StudentCreateRequest request) {
        studentService.add(request);
        return Result.success();
    }

    /** 2.5 修改 */
    @PutMapping
    public Result<Void> update(@RequestBody StudentUpdateRequest request) {
        studentService.update(request);
        return Result.success();
    }

    /** 2.6 删除 */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        studentService.deleteById(id);
        return Result.success();
    }
}
