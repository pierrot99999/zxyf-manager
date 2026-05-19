package com.example.hello.mapper;

import com.example.hello.entity.Clazz;
import com.example.hello.vo.ClassVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ClassMapper {

    List<ClassVO> selectAllVO();

    List<ClassVO> selectByCondition(@Param("name") String name,
                                    @Param("teacherName") String teacherName,
                                    @Param("status") Integer status);

    ClassVO selectVOById(Integer id);

    int insert(Clazz clazz);

    int update(Clazz clazz);

    int deleteById(Integer id);

    long countByName(@Param("name") String name, @Param("excludeId") Integer excludeId);
}
