package com.example.hello.service.impl;

import com.example.hello.dto.ClassCreateRequest;
import com.example.hello.dto.ClassUpdateRequest;
import com.example.hello.entity.Clazz;
import com.example.hello.mapper.ClassMapper;
import com.example.hello.mapper.EmpMapper;
import com.example.hello.service.ClassService;
import com.example.hello.vo.ClassPageData;
import com.example.hello.vo.ClassVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ClassServiceImpl implements ClassService {

    /** emp 表中「班主任」职位编码（与表注释一致：1=班主任） */
    private static final int EMP_POSITION_CLASS_TEACHER = 1;

    private final ClassMapper classMapper;
    private final EmpMapper empMapper;

    @Override
    public List<ClassVO> listAll() {
        return classMapper.selectAllVO();
    }

    @Override
    public ClassPageData page(String name, String teacherName, Integer status, int page, int pageSize) {
        PageHelper.startPage(page, pageSize);
        List<ClassVO> rows = classMapper.selectByCondition(name, teacherName, status);
        PageInfo<ClassVO> info = new PageInfo<>(rows);
        return new ClassPageData(info.getTotal(), info.getList());
    }

    @Override
    public ClassVO getById(Integer id) {
        Objects.requireNonNull(id, "班级ID不能为空");
        ClassVO vo = classMapper.selectVOById(id);
        if (vo == null) {
            throw new RuntimeException("班级不存在: " + id);
        }
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(ClassCreateRequest request) {
        Objects.requireNonNull(request, "请求体不能为空");
        validateName(request.getName(), null);
        validateCommonFields(request.getClassroom(), request.getTeacherName(), request.getStartDate(), request.getStatus(), true);
        int status = request.getStatus() == null ? 0 : request.getStatus();
        if (status < 0 || status > 2) {
            throw new IllegalArgumentException("班级状态无效");
        }

        Clazz clazz = new Clazz();
        clazz.setName(request.getName().trim());
        clazz.setClassroom(request.getClassroom());
        clazz.setTeacherId(resolveTeacherId(request.getTeacherName()));
        clazz.setStartDate(request.getStartDate());
        clazz.setEndDate(request.getEndDate());
        clazz.setStatus(status);
        classMapper.insert(clazz);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(ClassUpdateRequest request) {
        Objects.requireNonNull(request, "请求体不能为空");
        Objects.requireNonNull(request.getId(), "班级ID不能为空");
        ClassVO existing = classMapper.selectVOById(request.getId());
        if (existing == null) {
            throw new RuntimeException("班级不存在: " + request.getId());
        }
        validateName(request.getName(), request.getId());
        validateCommonFields(request.getClassroom(), request.getTeacherName(), request.getStartDate(), request.getStatus(), false);

        Clazz clazz = new Clazz();
        clazz.setId(request.getId());
        clazz.setName(request.getName().trim());
        clazz.setClassroom(request.getClassroom());
        clazz.setTeacherId(resolveTeacherId(request.getTeacherName()));
        clazz.setStartDate(request.getStartDate());
        clazz.setEndDate(request.getEndDate());
        clazz.setStatus(request.getStatus());
        classMapper.update(clazz);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Integer id) {
        Objects.requireNonNull(id, "班级ID不能为空");
        if (classMapper.selectVOById(id) == null) {
            throw new RuntimeException("班级不存在: " + id);
        }
        classMapper.deleteById(id);
    }

    private void validateName(String name, Integer excludeId) {
        if (!StringUtils.hasText(name)) {
            throw new IllegalArgumentException("培训班名称不能为空");
        }
        if (classMapper.countByName(name.trim(), excludeId) > 0) {
            throw new IllegalArgumentException("培训班名称已存在");
        }
    }

    private void validateCommonFields(Integer classroom, String teacherName, LocalDate startDate,
                                      Integer status, boolean create) {
        if (classroom == null) {
            throw new IllegalArgumentException("教室编号不能为空");
        }
        if (!StringUtils.hasText(teacherName)) {
            throw new IllegalArgumentException("班主任姓名不能为空（须选择员工表中职位为班主任的员工）");
        }
        if (startDate == null) {
            throw new IllegalArgumentException("开课时间不能为空");
        }
        if (!create) {
            if (status == null) {
                throw new IllegalArgumentException("班级状态不能为空");
            }
            if (status < 0 || status > 2) {
                throw new IllegalArgumentException("班级状态无效");
            }
        }
    }

    /**
     * 仅允许员工表中 position=1（班主任）的员工；写入 class.teacher_id 为员工主键。
     */
    private Integer resolveTeacherId(String teacherName) {
        List<Integer> ids = empMapper.selectIdsByEmpNameAndPosition(teacherName.trim(), EMP_POSITION_CLASS_TEACHER);
        if (ids.isEmpty()) {
            throw new IllegalArgumentException(
                    "没有这样的人：未找到可作为班主任的员工（姓名需在员工表中存在且职位为「班主任」，position=1）"
                            + (StringUtils.hasText(teacherName) ? "，当前填写：" + teacherName.trim() : ""));
        }
        if (ids.size() > 1) {
            throw new IllegalArgumentException(
                    "存在多名同名的班主任员工，请在员工信息中区分姓名后再试: " + teacherName);
        }
        return ids.get(0);
    }
}
