package com.festival.greeting.repository;

import com.festival.greeting.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FriendRepository extends JpaRepository<Friend, Long> {
    List<Friend> findByUserId(Long userId);
    
    List<Friend> findByUserIdAndGroupId(Long userId, Long groupId);
    
    List<Friend> findByUserIdAndIsFavoriteTrue(Long userId);
    
    @Query("SELECT f FROM Friend f WHERE f.userId = :userId AND " +
           "(LOWER(f.nickname) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(f.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(f.phone) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Friend> findByUserIdAndKeyword(@Param("userId") Long userId, @Param("keyword") String keyword);
}