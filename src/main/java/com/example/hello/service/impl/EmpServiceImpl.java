package com.example.hello.service.impl;

import com.example.hello.entity.Emp;
import com.example.hello.entity.EmpExpr;
import com.example.hello.mapper.DeptMapper;
import com.example.hello.mapper.EmpExprMapper;
import com.example.hello.mapper.EmpMapper;
import com.example.hello.service.EmpService;
import com.example.hello.vo.EmpListVO;
import com.example.hello.vo.EmpPageData;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class EmpServiceImpl implements EmpService {

    private static final Pattern USERNAME = Pattern.compile("^[A-Za-z]{2,20}$");
    private static final Pattern NAME_CN = Pattern.compile("^[\\u4e00-\\u9fa5]{2,10}$");
    private static final Pattern PHONE = Pattern.compile("^\\d{11}$");

    private final EmpMapper empMapper;
    private final EmpExprMapper empExprMapper;
    private final DeptMapper deptMapper;

    @Override
    public EmpPageData page(String name, Integer gender, String begin, String end, int page, int pageSize) {
        PageHelper.startPage(page, pageSize);
        List<EmpListVO> rows = empMapper.selectByCondition(name, gender, begin, end);
        PageInfo<EmpListVO> info = new PageInfo<>(rows);
        return new EmpPageData(info.getTotal(), info.getList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByIds(String ids) {
        if (!StringUtils.hasText(ids)) {
            throw new IllegalArgumentException("请选择要删除的员工");
        }
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .toList();
        if (idList.isEmpty()) {
            throw new IllegalArgumentException("无效的员工ID");
        }
        empExprMapper.deleteByEmpIds(idList);
        empMapper.deleteByIds(idList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(Emp emp) {
        validateEmpCommon(emp, false, null);
        validateExprList(emp.getExprList(), true);
        if (emp.getPassword() == null || emp.getPassword().isBlank()) {
            emp.setPassword("123456");
        }
        empMapper.insert(emp);
        persistExpr(emp.getId(), emp.getExprList());
    }

    @Override
    public Emp getById(Integer id) {
        Objects.requireNonNull(id, "员工ID不能为空");
        Emp emp = empMapper.selectById(id);
        if (emp == null) {
            throw new RuntimeException("员工不存在: " + id);
        }
        emp.setExprList(empExprMapper.selectByEmpId(id));
        return emp;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Emp emp) {
        Objects.requireNonNull(emp.getId(), "员工ID不能为空");
        Emp existing = empMapper.selectById(emp.getId());
        if (existing == null) {
            throw new RuntimeException("员工不存在: " + emp.getId());
        }
        validateEmpCommon(emp, true, emp.getId());
        validateExprList(emp.getExprList(), false);
        if (emp.getPassword() == null || emp.getPassword().isBlank()) {
            emp.setPassword(existing.getPassword());
        }
        empMapper.update(emp);
        empExprMapper.deleteByEmpId(emp.getId());
        persistExpr(emp.getId(), emp.getExprList());
    }

    @Override
    public List<Emp> listAll() {
        return empMapper.selectAllOrderByUpdateTimeDesc();
    }

    private void persistExpr(Integer empId, List<EmpExpr> exprList) {
        if (exprList == null || exprList.isEmpty()) {
            return;
        }
        List<EmpExpr> batch = exprList.stream().map(e -> {
            EmpExpr copy = new EmpExpr();
            copy.setEmpId(empId);
            copy.setCompany(e.getCompany());
            copy.setPosition(e.getPosition());
            copy.setStartDate(e.getStartDate());
            copy.setEndDate(e.getEndDate());
            return copy;
        }).toList();
        if (!batch.isEmpty()) {
            empExprMapper.insertBatch(batch);
        }
    }

    private void validateEmpCommon(Emp emp, boolean isUpdate, Integer excludeId) {
        Objects.requireNonNull(emp, "员工信息不能为空");
        if (!StringUtils.hasText(emp.getUsername()) || !USERNAME.matcher(emp.getUsername()).matches()) {
            throw new IllegalArgumentException("用户名必须为2-20位英文字母");
        }
        if (!StringUtils.hasText(emp.getName()) || !NAME_CN.matcher(emp.getName()).matches()) {
            throw new IllegalArgumentException("姓名必须为2-10位中文");
        }
        if (emp.getGender() == null || (emp.getGender() != 1 && emp.getGender() != 2)) {
            throw new IllegalArgumentException("性别无效");
        }
        if (!StringUtils.hasText(emp.getPhone()) || !PHONE.matcher(emp.getPhone()).matches()) {
            throw new IllegalArgumentException("手机号必须为11位数字");
        }
        if (emp.getPosition() == null || emp.getPosition() < 1 || emp.getPosition() > 5) {
            throw new IllegalArgumentException("职位无效");
        }
        if (emp.getSalary() == null) {
            throw new IllegalArgumentException("薪资不能为空");
        }
        if (!StringUtils.hasText(emp.getImage())) {
            throw new IllegalArgumentException("头像不能为空");
        }
        if (emp.getHireDate() == null) {
            throw new IllegalArgumentException("入职日期不能为空");
        }
        if (emp.getDeptId() == null) {
            throw new IllegalArgumentException("部门不能为空");
        }
        deptMapper.findById(emp.getDeptId())
                .orElseThrow(() -> new IllegalArgumentException("部门不存在: " + emp.getDeptId()));

        if (empMapper.countByUsername(emp.getUsername(), isUpdate ? excludeId : null) > 0) {
            throw new IllegalArgumentException("用户名已存在");
        }
        if (empMapper.countByPhone(emp.getPhone(), isUpdate ? excludeId : null) > 0) {
            throw new IllegalArgumentException("手机号已存在");
        }
    }

    /**
     * @param allowEmpty true：新增员工可不填工作经历；false：修改时仍至少一条
     */
    private void validateExprList(List<EmpExpr> exprList, boolean allowEmpty) {
        if (exprList == null || exprList.isEmpty()) {
            if (allowEmpty) {
                return;
            }
            throw new IllegalArgumentException("至少需要一条工作经历");
        }
        for (EmpExpr e : exprList) {
            if (e == null) {
                throw new IllegalArgumentException("工作经历不能为空");
            }
            if (!StringUtils.hasText(e.getCompany()) || e.getCompany().length() < 2 || e.getCompany().length() > 50) {
                throw new IllegalArgumentException("公司名称长度需在2-50字符");
            }
            if (!StringUtils.hasText(e.getPosition()) || e.getPosition().length() < 2 || e.getPosition().length() > 50) {
                throw new IllegalArgumentException("职位名称长度需在2-50字符");
            }
            if (e.getStartDate() == null || e.getEndDate() == null) {
                throw new IllegalArgumentException("工作经历起止日期不能为空");
            }
            if (e.getStartDate().isAfter(e.getEndDate())) {
                throw new IllegalArgumentException("工作经历开始日期不能晚于结束日期");
            }
        }
    }
}
