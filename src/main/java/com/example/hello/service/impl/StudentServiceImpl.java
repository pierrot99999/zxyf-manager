package com.example.hello.service.impl;

import com.example.hello.dto.StudentCreateRequest;
import com.example.hello.dto.StudentUpdateRequest;
import com.example.hello.entity.Student;
import com.example.hello.mapper.ClassMapper;
import com.example.hello.mapper.StudentMapper;
import com.example.hello.service.StudentService;
import com.example.hello.vo.StudentPageData;
import com.example.hello.vo.StudentVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private static final Pattern STU_NAME = Pattern.compile("^[\\u4e00-\\u9fa5]{2,10}$");
    private static final Pattern STU_NO = Pattern.compile("^\\d{8}$");
    private static final Pattern PHONE = Pattern.compile("^\\d{11}$");
    private static final Pattern ID_CARD = Pattern.compile("^[1-9]\\d{5}(19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[\\dXx]$");

    private final StudentMapper studentMapper;
    private final ClassMapper classMapper;

    @Override
    public List<StudentVO> listAll() {
        return studentMapper.selectAllVO();
    }

    @Override
    public StudentPageData page(String stuName, String stuNo, Integer gender, Integer education,
                                Integer classId, String className, String teacherName,
                                int page, int pageSize) {
        PageHelper.startPage(page, pageSize);
        List<StudentVO> rows = studentMapper.selectByCondition(
                stuName, stuNo, gender, education, classId, className, teacherName);
        PageInfo<StudentVO> info = new PageInfo<>(rows);
        return new StudentPageData(info.getTotal(), info.getList());
    }

    @Override
    public StudentVO getById(Integer id) {
        Objects.requireNonNull(id, "学生ID不能为空");
        StudentVO vo = studentMapper.selectVOById(id);
        if (vo == null) {
            throw new RuntimeException("学生不存在: " + id);
        }
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(StudentCreateRequest request) {
        Objects.requireNonNull(request, "请求体不能为空");
        validateStudentFields(request.getStuName(), request.getStuNo(), request.getGender(),
                request.getPhone(), request.getIdCard(), request.getEducation(), request.getClassId(), null);
        Student student = toEntity(request);
        studentMapper.insert(student);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(StudentUpdateRequest request) {
        Objects.requireNonNull(request, "请求体不能为空");
        Objects.requireNonNull(request.getId(), "学生ID不能为空");
        if (studentMapper.selectVOById(request.getId()) == null) {
            throw new RuntimeException("学生不存在: " + request.getId());
        }
        validateStudentFields(request.getStuName(), request.getStuNo(), request.getGender(),
                request.getPhone(), request.getIdCard(), request.getEducation(), request.getClassId(), request.getId());
        Student student = toEntity(request);
        student.setId(request.getId());
        studentMapper.update(student);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Integer id) {
        Objects.requireNonNull(id, "学生ID不能为空");
        if (studentMapper.selectVOById(id) == null) {
            throw new RuntimeException("学生不存在: " + id);
        }
        studentMapper.deleteById(id);
    }

    private Student toEntity(StudentCreateRequest request) {
        Student student = new Student();
        student.setStuName(request.getStuName().trim());
        student.setStuNo(request.getStuNo().trim());
        student.setGender(request.getGender());
        student.setPhone(request.getPhone().trim());
        student.setIdCard(request.getIdCard().trim());
        student.setEducation(request.getEducation());
        student.setGraduateDate(request.getGraduateDate());
        student.setClassId(request.getClassId());
        return student;
    }

    private Student toEntity(StudentUpdateRequest request) {
        Student student = new Student();
        student.setStuName(request.getStuName().trim());
        student.setStuNo(request.getStuNo().trim());
        student.setGender(request.getGender());
        student.setPhone(request.getPhone().trim());
        student.setIdCard(request.getIdCard().trim());
        student.setEducation(request.getEducation());
        student.setGraduateDate(request.getGraduateDate());
        student.setClassId(request.getClassId());
        return student;
    }

    private void validateStudentFields(String stuName, String stuNo, Integer gender, String phone,
                                       String idCard, Integer education, Integer classId, Integer excludeId) {
        if (!StringUtils.hasText(stuName) || !STU_NAME.matcher(stuName.trim()).matches()) {
            throw new IllegalArgumentException("学生姓名必须为2-10位中文");
        }
        if (!StringUtils.hasText(stuNo) || !STU_NO.matcher(stuNo.trim()).matches()) {
            throw new IllegalArgumentException("学号必须为8位数字");
        }
        if (studentMapper.countByStuNo(stuNo.trim(), excludeId) > 0) {
            throw new IllegalArgumentException("学号已存在");
        }
        if (gender == null || (gender != 1 && gender != 2)) {
            throw new IllegalArgumentException("性别无效");
        }
        if (!StringUtils.hasText(phone) || !PHONE.matcher(phone.trim()).matches()) {
            throw new IllegalArgumentException("手机号必须为11位数字");
        }
        if (!StringUtils.hasText(idCard) || !ID_CARD.matcher(idCard.trim()).matches()) {
            throw new IllegalArgumentException("身份证号格式不正确");
        }
        if (education == null || education < 1 || education > 6) {
            throw new IllegalArgumentException("最高学历无效");
        }
        if (classId == null) {
            throw new IllegalArgumentException("所属班级不能为空");
        }
        if (classMapper.selectVOById(classId) == null) {
            throw new IllegalArgumentException("所属班级不存在: " + classId);
        }
    }
}
