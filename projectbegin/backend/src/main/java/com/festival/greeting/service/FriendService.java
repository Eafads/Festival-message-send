package com.festival.greeting.service;

import com.festival.greeting.entity.Friend;

import java.util.List;
import java.util.Optional;

public interface FriendService {
    List<Friend> getAllFriends(Long userId);
    Optional<Friend> getFriendById(Long id);
    Friend createFriend(Friend friend);
    Friend updateFriend(Long id, Friend friendDetails);
    void deleteFriend(Long id);
    List<Friend> getFriendsByGroup(Long userId, Long groupId);
    List<Friend> getFavoriteFriends(Long userId);
    List<Friend> searchFriends(Long userId, String keyword);
}