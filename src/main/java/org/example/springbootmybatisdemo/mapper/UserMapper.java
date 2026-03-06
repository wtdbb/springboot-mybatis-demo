package org.example.springbootmybatisdemo.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.springbootmybatisdemo.entity.User;

import java.util.List;

@Mapper
public interface UserMapper {
    // 原有方法：查询第一条、查询所有
    @Select("SELECT * FROM user LIMIT 1")
    User getFirstUser();
    @Select("SELECT * FROM user")
    List<User> getAllUsers();

    // 新增：插入用户（#{name} #{age} 对应User对象的属性）
    @Insert("INSERT INTO user (name, age) VALUES (#{name}, #{age})")
    int insertUser(User user); // 返回值：影响的行数（1=插入成功）
}