package com.example.hello.mapper;

import com.example.hello.entity.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

/**
 * 部门数据访问层
 */
@Mapper
public interface DeptMapper {

    /**
     * 查询所有部门
     * @return 部门列表
     */
    @Select("SELECT id, name, create_time AS createTime, update_time AS updateTime FROM dept ORDER BY id")
    List<Dept> findAll();

    /**
     * 根据ID查询部门
     * @param id 部门ID
     * @return Optional包装的部门对象
     */
    @Select("SELECT id, name, create_time AS createTime, update_time AS updateTime FROM dept WHERE id = #{id}")
    Optional<Dept> findById(Integer id);

    /**
     * 添加部门
     * @param dept 部门对象
     * @return 影响行数
     */
    @Insert("INSERT INTO dept (name) VALUES (#{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Dept dept);

    /**
     * 更新部门
     * @param dept 部门对象
     * @return 影响行数
     */
    @Update("UPDATE dept SET name = #{name} WHERE id = #{id}")
    int update(Dept dept);

    /**
     * 删除部门
     * @param id 部门ID
     * @return 影响行数
     */
    @Delete("DELETE FROM dept WHERE id = #{id}")
    int deleteById(Integer id);

    /**
     * 检查部门名称是否已存在
     * @param name 部门名称
     * @return 存在的数量
     */
    @Select("SELECT COUNT(*) FROM dept WHERE name = #{name}")
    long countByName(String name);

    /**
     * 检查部门名称是否已存在（排除指定ID）
     * @param name 部门名称
     * @param id 排除的ID
     * @return 存在的数量
     */
    @Select("SELECT COUNT(*) FROM dept WHERE name = #{name} AND id != #{id}")
    long countByNameExcludeId(@Param("name") String name, @Param("id") Integer id);
}
