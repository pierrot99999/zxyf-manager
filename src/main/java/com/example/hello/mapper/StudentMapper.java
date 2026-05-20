package com.example.hello.mapper;

import com.example.hello.entity.Student;
import com.example.hello.vo.StudentVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<StudentVO> selectAllVO();

    List<StudentVO> selectByCondition(@Param("stuName") String stuName,
                                      @Param("stuNo") String stuNo,
                                      @Param("gender") Integer gender,
                                      @Param("education") Integer education,
                                      @Param("classId") Integer classId,
                                      @Param("className") String className,
                                      @Param("teacherName") String teacherName);

    StudentVO selectVOById(Integer id);

    int insert(Student student);

    int update(Student student);

    int deleteById(Integer id);

    long countByStuNo(@Param("stuNo") String stuNo, @Param("excludeId") Integer excludeId);
}
