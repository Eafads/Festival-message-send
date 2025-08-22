package com.festival.greeting.controller;

import com.festival.greeting.dto.friend.*;
import com.festival.greeting.entity.Friend;
import com.festival.greeting.entity.FriendGroup;
import com.festival.greeting.service.FriendService;
import com.festival.greeting.service.FriendGroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/v1/api/friends")
@Tag(name = "好友管理", description = "好友和好友分组相关操作API")
public class FriendController {
    private final FriendService friendService;
    private final FriendGroupService friendGroupService;

    public FriendController(FriendService friendService, FriendGroupService friendGroupService) {
        this.friendService = friendService;
        this.friendGroupService = friendGroupService;
    }

    @GetMapping
    @Operation(summary = "获取所有好友", description = "获取当前用户的所有好友列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取好友列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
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
    @Operation(summary = "根据ID获取好友", description = "根据好友ID获取特定好友的详细信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取好友信息",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendDTO.class))),
        @ApiResponse(responseCode = "404", description = "好友未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<FriendDTO> getFriendById(
            @Parameter(description = "好友ID", example = "1") 
            @PathVariable Long id) {
        return friendService.getFriendById(id)
                .map(this::convertToFriendDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "创建新好友", description = "创建一个新的好友")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "好友创建成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<FriendDTO> createFriend(
            @Parameter(description = "好友创建请求") 
            @Valid @RequestBody CreateFriendRequest createFriendRequest) {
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
    @Operation(summary = "更新好友", description = "根据好友ID更新好友信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "好友更新成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "404", description = "好友未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<FriendDTO> updateFriend(
            @Parameter(description = "好友ID", example = "1") 
            @PathVariable Long id, 
            @Parameter(description = "好友更新请求") 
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
    @Operation(summary = "删除好友", description = "根据好友ID删除指定好友")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "好友删除成功"),
        @ApiResponse(responseCode = "404", description = "好友未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<Void> deleteFriend(
            @Parameter(description = "好友ID", example = "1") 
            @PathVariable Long id) {
        friendService.deleteFriend(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/favorite")
    @Operation(summary = "切换好友收藏状态", description = "切换指定好友的收藏状态")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "好友收藏状态更新成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendDTO.class))),
        @ApiResponse(responseCode = "404", description = "好友未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<FriendDTO> toggleFavorite(
            @Parameter(description = "好友ID", example = "1") 
            @PathVariable Long id, 
            @Parameter(description = "收藏状态切换请求") 
            @RequestBody FavoriteToggleRequest favoriteToggleRequest) {
        Friend friend = friendService.getFriendById(id)
                .orElseThrow(() -> new RuntimeException("Friend not found with id: " + id));
        
        friend.setIsFavorite(favoriteToggleRequest.getIsFavorite());
        Friend updatedFriend = friendService.updateFriend(id, friend);
        return ResponseEntity.ok(convertToFriendDTO(updatedFriend));
    }

    // Friend Group endpoints
    @GetMapping("/groups")
    @Operation(summary = "获取所有好友分组", description = "获取当前用户的所有好友分组列表")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "成功获取好友分组列表",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendGroupDTO.class))),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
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
    @Operation(summary = "创建新好友分组", description = "创建一个新的好友分组")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "好友分组创建成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendGroupDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<FriendGroupDTO> createGroup(
            @Parameter(description = "好友分组创建请求") 
            @Valid @RequestBody CreateFriendGroupRequest createGroupRequest) {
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
    @Operation(summary = "更新好友分组", description = "根据好友分组ID更新分组信息")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "好友分组更新成功",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = FriendGroupDTO.class))),
        @ApiResponse(responseCode = "400", description = "请求参数错误"),
        @ApiResponse(responseCode = "404", description = "好友分组未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<FriendGroupDTO> updateGroup(
            @Parameter(description = "好友分组ID", example = "1") 
            @PathVariable Long id, 
            @Parameter(description = "好友分组更新请求") 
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
    @Operation(summary = "删除好友分组", description = "根据好友分组ID删除指定分组")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "好友分组删除成功"),
        @ApiResponse(responseCode = "404", description = "好友分组未找到"),
        @ApiResponse(responseCode = "500", description = "服务器内部错误")
    })
    public ResponseEntity<Void> deleteGroup(
            @Parameter(description = "好友分组ID", example = "1") 
            @PathVariable Long id) {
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