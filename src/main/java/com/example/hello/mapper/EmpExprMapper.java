package com.example.hello.mapper;

import com.example.hello.entity.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmpExprMapper {

    List<EmpExpr> selectByEmpId(Integer empId);

    int insertBatch(@Param("list") List<EmpExpr> list);

    int deleteByEmpId(Integer empId);

    int deleteByEmpIds(@Param("empIds") List<Integer> empIds);
}
