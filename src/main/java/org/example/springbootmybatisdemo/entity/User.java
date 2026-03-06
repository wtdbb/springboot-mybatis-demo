package org.example.springbootmybatisdemo.entity;

// 对应数据库user表的实体类
public class User {
    private Long id;
    private String name;
    private Integer age;

    // getter方法（MyBatis查询需要）
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
