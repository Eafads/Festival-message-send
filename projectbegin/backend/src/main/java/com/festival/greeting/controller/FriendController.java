package com.festival.greeting.controller;

import com.festival.greeting.dto.friend.*;
import com.festival.greeting.entity.Friend;
import com.festival.greeting.entity.FriendGroup;
import com.festival.greeting.service.FriendService;
import com.festival.greeting.service.FriendGroupService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/friends")
public class FriendController {
    private final FriendService friendService;
    private final FriendGroupService friendGroupService;

    public FriendController(FriendService friendService, FriendGroupService friendGroupService) {
        this.friendService = friendService;
        this.friendGroupService = friendGroupService;
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<FriendDTO>> getAllFriends() {
        // In a real implementation, you would get the user ID from the security context
        Long userId = 1L; // Placeholder
        List<Friend> friends = friendService.getAllFriends(userId);
        List<FriendDTO> friendDTOs = friends.stream()
                .map(this::convertToFriendDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(friendDTOs);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<FriendDTO> getFriendById(@PathVariable Long id) {
        return friendService.getFriendById(id)
                .map(this::convertToFriendDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<FriendDTO> createFriend(@Valid @RequestBody CreateFriendRequest createFriendRequest) {
        // In a real implementation, you would get the user ID from the security context
        Long userId = 1L; // Placeholder
        Friend friend = new Friend(
                userId,
                createFriendRequest.getNickname(),
                createFriendRequest.getEmail(),
                createFriendRequest.getPhone(),
                createFriendRequest.getAvatarUrl(),
                createFriendRequest.getNotes(),
                createFriendRequest.getIsFavorite(),
                createFriendRequest.getGroupId()
        );
        
        Friend createdFriend = friendService.createFriend(friend);
        return ResponseEntity.ok(convertToFriendDTO(createdFriend));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<FriendDTO> updateFriend(@PathVariable Long id, 
                                                 @Valid @RequestBody UpdateFriendRequest updateFriendRequest) {
        Friend friendDetails = new Friend();
        friendDetails.setNickname(updateFriendRequest.getNickname());
        friendDetails.setEmail(updateFriendRequest.getEmail());
        friendDetails.setPhone(updateFriendRequest.getPhone());
        friendDetails.setAvatarUrl(updateFriendRequest.getAvatarUrl());
        friendDetails.setNotes(updateFriendRequest.getNotes());
        friendDetails.setIsFavorite(updateFriendRequest.getIsFavorite());
        friendDetails.setGroupId(updateFriendRequest.getGroupId());
        
        Friend updatedFriend = friendService.updateFriend(id, friendDetails);
        return ResponseEntity.ok(convertToFriendDTO(updatedFriend));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> deleteFriend(@PathVariable Long id) {
        friendService.deleteFriend(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/favorite")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<FriendDTO> toggleFavorite(@PathVariable Long id, 
                                                   @RequestBody FavoriteToggleRequest favoriteToggleRequest) {
        Friend friend = friendService.getFriendById(id)
                .orElseThrow(() -> new RuntimeException("Friend not found with id: " + id));
        
        friend.setIsFavorite(favoriteToggleRequest.getIsFavorite());
        Friend updatedFriend = friendService.updateFriend(id, friend);
        return ResponseEntity.ok(convertToFriendDTO(updatedFriend));
    }

    // Friend Group endpoints
    @GetMapping("/groups")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<FriendGroupDTO>> getAllGroups() {
        // In a real implementation, you would get the user ID from the security context
        Long userId = 1L; // Placeholder
        List<FriendGroup> groups = friendGroupService.getAllGroups(userId);
        List<FriendGroupDTO> groupDTOs = groups.stream()
                .map(this::convertToGroupDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(groupDTOs);
    }

    @PostMapping("/groups")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<FriendGroupDTO> createGroup(@Valid @RequestBody CreateFriendGroupRequest createGroupRequest) {
        // In a real implementation, you would get the user ID from the security context
        Long userId = 1L; // Placeholder
        FriendGroup group = new FriendGroup(
                userId,
                createGroupRequest.getName(),
                createGroupRequest.getDescription(),
                createGroupRequest.getColor(),
                createGroupRequest.getSortOrder()
        );
        
        FriendGroup createdGroup = friendGroupService.createGroup(group);
        return ResponseEntity.ok(convertToGroupDTO(createdGroup));
    }

    @PutMapping("/groups/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<FriendGroupDTO> updateGroup(@PathVariable Long id, 
                                                     @Valid @RequestBody UpdateFriendGroupRequest updateGroupRequest) {
        FriendGroup groupDetails = new FriendGroup();
        groupDetails.setName(updateGroupRequest.getName());
        groupDetails.setDescription(updateGroupRequest.getDescription());
        groupDetails.setColor(updateGroupRequest.getColor());
        groupDetails.setSortOrder(updateGroupRequest.getSortOrder());
        
        FriendGroup updatedGroup = friendGroupService.updateGroup(id, groupDetails);
        return ResponseEntity.ok(convertToGroupDTO(updatedGroup));
    }

    @DeleteMapping("/groups/{id}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> deleteGroup(@PathVariable Long id) {
        friendGroupService.deleteGroup(id);
        return ResponseEntity.noContent().build();
    }

    private FriendDTO convertToFriendDTO(Friend friend) {
        return new FriendDTO(
                friend.getId(),
                friend.getUserId(),
                friend.getNickname(),
                friend.getEmail(),
                friend.getPhone(),
                friend.getAvatarUrl(),
                friend.getNotes(),
                friend.getIsFavorite(),
                friend.getGroupId()
        );
    }

    private FriendGroupDTO convertToGroupDTO(FriendGroup group) {
        return new FriendGroupDTO(
                group.getId(),
                group.getUserId(),
                group.getName(),
                group.getDescription(),
                group.getColor(),
                group.getSortOrder()
        );
    }
}