package com.example.notes.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * 对应数据库中的 users 表，一个 User 对象 = 表里的一行数据
 */
@Entity                     // 声明这是一个 JPA 实体，会映射到数据库的一张表
@Table(name = "users")      // 指定表名为 users（避免使用数据库关键字 user）
public class User {

    /**
     * 主键 ID
     * 由数据库自增生成（MySQL 的 AUTO_INCREMENT），保存时不需要手动赋值
     */
    @Id                                                     // 标记为主键
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // 主键生成策略：数据库自增
    private Long id;

    /**
     * 用户名
     * 不能为空、不能重复、最长 50 个字符
     * 对应 SQL：username VARCHAR(50) NOT NULL UNIQUE
     */
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    /**
     * 密码
     * 不能为空，默认长度 255
     * 注意：应存储加密后的密码（如 BCrypt），不要存明文
     */
    @Column(nullable = false)
    private String password;

    /**
     * 创建时间（注册时间）
     * 不能为空；updatable = false 表示插入后不允许再修改
     * 数据库中的列名会自动转换为 created_at
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * 生命周期回调：在数据第一次保存到数据库之前自动执行
     * 用于自动填充创建时间，业务代码中无需手动设置
     */
    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // ==================== Getter / Setter ====================
    // JPA 和 Spring 通过这些方法读取和设置字段的值

    public Long getId() {
        return id;
    }

    // id 由数据库自动生成，一般不需要手动设置，后续可考虑删除此方法
    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


}