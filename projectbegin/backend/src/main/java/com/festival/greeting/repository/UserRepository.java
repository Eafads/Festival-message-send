package com.festival.greeting.repository;

import com.festival.greeting.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 用户数据访问接口
 * 提供用户相关的数据库操作方法
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    /**
     * 根据用户名查找用户
     * 
     * @param username 用户名
     * @return Optional包装的用户对象
     */
    Optional<User> findByUsername(String username);
    
    /**
     * 根据邮箱地址查找用户
     * 
     * @param email 邮箱地址
     * @return Optional包装的用户对象
     */
    Optional<User> findByEmail(String email);
    
    /**
     * 检查用户名是否存在
     * 
     * @param username 用户名
     * @return true表示用户名已存在，false表示用户名不存在
     */
    Boolean existsByUsername(String username);
    
    /**
     * 检查邮箱地址是否存在
     * 
     * @param email 邮箱地址
     * @return true表示邮箱已存在，false表示邮箱不存在
     */
    Boolean existsByEmail(String email);
}