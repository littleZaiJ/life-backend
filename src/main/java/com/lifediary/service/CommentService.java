package com.lifediary.service;

import com.lifediary.dto.CommentDTO;
import com.lifediary.entity.Comment;
import com.lifediary.entity.User;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * 评论服务接口
 */
public interface CommentService {
    
    /**
     * 创建评论
     */
    CommentDTO createComment(CommentDTO commentDTO, User author);
    
    /**
     * 更新评论
     */
    CommentDTO updateComment(Long id, CommentDTO commentDTO, User author);
    
    /**
     * 删除评论
     */
    void deleteComment(Long id, User author);
    
    /**
     * 根据ID获取评论
     */
    CommentDTO getCommentById(Long id, User currentUser);
    
    /**
     * 获取墓志铭的评论列表
     */
    Page<CommentDTO> getCommentsByMemorial(Long memorialId, int page, int size, User currentUser);
    
    /**
     * 获取用户的评论列表
     */
    Page<CommentDTO> getCommentsByUser(User user, int page, int size);
    
    /**
     * 获取用户点赞的评论列表
     */
    Page<CommentDTO> getLikedComments(User user, int page, int size);
    
    /**
     * 点赞/取消点赞评论
     */
    CommentDTO toggleLike(Long commentId, User user);
}
