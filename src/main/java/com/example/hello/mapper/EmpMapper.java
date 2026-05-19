package com.example.hello.mapper;

import com.example.hello.entity.Emp;
import com.example.hello.vo.EmpListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpMapper {

    List<EmpListVO> selectByCondition(@Param("name") String name,
                                      @Param("gender") Integer gender,
                                      @Param("begin") String begin,
                                      @Param("end") String end);

    Emp selectById(Integer id);

    List<Emp> selectAllOrderByUpdateTimeDesc();

    int insert(Emp emp);

    int update(Emp emp);

    int deleteByIds(@Param("ids") List<Integer> ids);

    long countByUsername(@Param("username") String username, @Param("excludeId") Integer excludeId);

    long countByPhone(@Param("phone") String phone, @Param("excludeId") Integer excludeId);

    Emp selectByUsername(@Param("username") String username);

    /** 按员工姓名与职位精确匹配；用于绑定培训班班主任（仅 position=1） */
    @Select("SELECT id FROM emp WHERE name = #{name} AND position = #{position} ORDER BY id")
    List<Integer> selectIdsByEmpNameAndPosition(@Param("name") String name, @Param("position") int position);
}
