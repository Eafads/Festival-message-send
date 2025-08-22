package com.festival.greeting.service;

import com.festival.greeting.entity.FriendGroup;
import com.festival.greeting.repository.FriendGroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FriendGroupServiceImpl implements FriendGroupService {
    private final FriendGroupRepository friendGroupRepository;

    public FriendGroupServiceImpl(FriendGroupRepository friendGroupRepository) {
        this.friendGroupRepository = friendGroupRepository;
    }

    @Override
    public List<FriendGroup> getAllGroups(Long userId) {
        return friendGroupRepository.findByUserId(userId);
    }

    @Override
    public Optional<FriendGroup> getGroupById(Long id) {
        return friendGroupRepository.findById(id);
    }

    @Override
    public FriendGroup createGroup(FriendGroup group) {
        return friendGroupRepository.save(group);
    }

    @Override
    public FriendGroup updateGroup(Long id, FriendGroup groupDetails) {
        FriendGroup group = friendGroupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Friend group not found with id: " + id));

        group.setName(groupDetails.getName());
        group.setDescription(groupDetails.getDescription());
        group.setColor(groupDetails.getColor());
        group.setSortOrder(groupDetails.getSortOrder());

        return friendGroupRepository.save(group);
    }

    @Override
    public void deleteGroup(Long id) {
        FriendGroup group = friendGroupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Friend group not found with id: " + id));

        friendGroupRepository.delete(group);
    }

    @Override
    public List<FriendGroup> getGroupsByUserOrdered(Long userId) {
        return friendGroupRepository.findByUserIdOrderBySortOrderAsc(userId);
    }
}