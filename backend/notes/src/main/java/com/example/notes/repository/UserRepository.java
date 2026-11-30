package com.example.notes.repository;

import com.example.notes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * 用户数据访问接口，提供对用户实体的持久化及查询操作。
 */
public interface UserRepository extends JpaRepository<User,Long> {
    /**
     * 根据用户名查询用户。
     *
     * @param username 用户名
     * @return 匹配的用户；不存在时返回空的 Optional
     */
    Optional<User> findByUsername(String username);

    /**
     * 判断指定用户名是否已存在。
     *
     * @param username 待检查的用户名
     * @return 如果用户名已存在则返回 true，否则返回 false
     */
    boolean existsByUsername(String username);
}
