package com.festival.greeting.service;

import com.festival.greeting.entity.Friend;
import com.festival.greeting.repository.FriendRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FriendServiceImpl implements FriendService {
    private final FriendRepository friendRepository;

    public FriendServiceImpl(FriendRepository friendRepository) {
        this.friendRepository = friendRepository;
    }

    @Override
    public List<Friend> getAllFriends(Long userId) {
        return friendRepository.findByUserId(userId);
    }

    @Override
    public Optional<Friend> getFriendById(Long id) {
        return friendRepository.findById(id);
    }

    @Override
    public Friend createFriend(Friend friend) {
        return friendRepository.save(friend);
    }

    @Override
    public Friend updateFriend(Long id, Friend friendDetails) {
        Friend friend = friendRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Friend not found with id: " + id));

        friend.setNickname(friendDetails.getNickname());
        friend.setEmail(friendDetails.getEmail());
        friend.setPhone(friendDetails.getPhone());
        friend.setAvatarUrl(friendDetails.getAvatarUrl());
        friend.setNotes(friendDetails.getNotes());
        friend.setIsFavorite(friendDetails.getIsFavorite());
        friend.setGroupId(friendDetails.getGroupId());

        return friendRepository.save(friend);
    }

    @Override
    public void deleteFriend(Long id) {
        Friend friend = friendRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Friend not found with id: " + id));

        friendRepository.delete(friend);
    }

    @Override
    public List<Friend> getFriendsByGroup(Long userId, Long groupId) {
        return friendRepository.findByUserIdAndGroupId(userId, groupId);
    }

    @Override
    public List<Friend> getFavoriteFriends(Long userId) {
        return friendRepository.findByUserIdAndIsFavoriteTrue(userId);
    }

    @Override
    public List<Friend> searchFriends(Long userId, String keyword) {
        return friendRepository.findByUserIdAndKeyword(userId, keyword);
    }
}