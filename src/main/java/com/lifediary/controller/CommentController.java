package com.lifediary.controller;

import com.lifediary.dto.CommentDTO;
import com.lifediary.entity.User;
import com.lifediary.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

/**
 * 评论控制器
 */
@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class CommentController {
    
    private final CommentService commentService;
    
    /**
     * 创建评论
     */
    @PostMapping
    public ResponseEntity<CommentDTO> createComment(
            @Valid @RequestBody CommentDTO commentDTO,
            @AuthenticationPrincipal User currentUser) {
        log.info("创建评论请求，用户：{}", currentUser.getUsername());
        
        CommentDTO createdComment = commentService.createComment(commentDTO, currentUser);
        return ResponseEntity.ok(createdComment);
    }
    
    /**
     * 更新评论
     */
    @PutMapping("/{id}")
    public ResponseEntity<CommentDTO> updateComment(
            @PathVariable Long id,
            @Valid @RequestBody CommentDTO commentDTO,
            @AuthenticationPrincipal User currentUser) {
        log.info("更新评论请求，ID：{}，用户：{}", id, currentUser.getUsername());
        
        CommentDTO updatedComment = commentService.updateComment(id, commentDTO, currentUser);
        return ResponseEntity.ok(updatedComment);
    }
    
    /**
     * 删除评论
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        log.info("删除评论请求，ID：{}，用户：{}", id, currentUser.getUsername());
        
        commentService.deleteComment(id, currentUser);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 获取评论详情
     */
    @GetMapping("/{id}")
    public ResponseEntity<CommentDTO> getCommentById(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取评论详情请求，ID：{}", id);
        
        CommentDTO comment = commentService.getCommentById(id, currentUser);
        return ResponseEntity.ok(comment);
    }
    
    /**
     * 获取墓志铭的评论列表
     */
    @GetMapping("/memorial/{memorialId}")
    public ResponseEntity<Page<CommentDTO>> getCommentsByMemorial(
            @PathVariable Long memorialId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取墓志铭评论列表请求，墓志铭ID：{}，页码：{}，大小：{}", memorialId, page, size);
        
        Page<CommentDTO> comments = commentService.getCommentsByMemorial(memorialId, page, size, currentUser);
        return ResponseEntity.ok(comments);
    }
    
    /**
     * 获取用户的评论列表
     */
    @GetMapping("/user")
    public ResponseEntity<Page<CommentDTO>> getCommentsByUser(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取用户评论列表请求，用户：{}，页码：{}，大小：{}", currentUser.getUsername(), page, size);
        
        Page<CommentDTO> comments = commentService.getCommentsByUser(currentUser, page, size);
        return ResponseEntity.ok(comments);
    }
    
    /**
     * 获取用户点赞的评论列表
     */
    @GetMapping("/liked")
    public ResponseEntity<Page<CommentDTO>> getLikedComments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取用户点赞的评论列表请求，用户：{}，页码：{}，大小：{}", currentUser.getUsername(), page, size);
        
        Page<CommentDTO> comments = commentService.getLikedComments(currentUser, page, size);
        return ResponseEntity.ok(comments);
    }
    
    /**
     * 点赞/取消点赞评论
     */
    @PostMapping("/{id}/like")
    public ResponseEntity<CommentDTO> toggleLike(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        log.info("切换评论点赞状态请求，评论ID：{}，用户：{}", id, currentUser.getUsername());
        
        CommentDTO comment = commentService.toggleLike(id, currentUser);
        return ResponseEntity.ok(comment);
    }
}
