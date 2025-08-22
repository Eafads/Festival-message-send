package com.festival.greeting.service;

import com.festival.greeting.entity.FriendGroup;

import java.util.List;
import java.util.Optional;

public interface FriendGroupService {
    List<FriendGroup> getAllGroups(Long userId);
    Optional<FriendGroup> getGroupById(Long id);
    FriendGroup createGroup(FriendGroup group);
    FriendGroup updateGroup(Long id, FriendGroup groupDetails);
    void deleteGroup(Long id);
    List<FriendGroup> getGroupsByUserOrdered(Long userId);
}