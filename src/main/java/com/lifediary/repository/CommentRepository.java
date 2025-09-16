package com.lifediary.repository;

import com.lifediary.entity.Comment;
import com.lifediary.entity.Memorial;
import com.lifediary.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 评论Repository
 */
@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    
    /**
     * 根据墓志铭查找评论
     */
    Page<Comment> findByMemorialAndStatusAndParentIsNull(Memorial memorial, Comment.CommentStatus status, Pageable pageable);
    
    /**
     * 根据作者查找评论
     */
    Page<Comment> findByAuthorAndStatus(User author, Comment.CommentStatus status, Pageable pageable);
    
    /**
     * 根据父评论查找子评论
     */
    List<Comment> findByParentAndStatusOrderByCreatedAtAsc(Comment parent, Comment.CommentStatus status);
    
    /**
     * 统计墓志铭的评论数量
     */
    long countByMemorialAndStatus(Memorial memorial, Comment.CommentStatus status);
    
    /**
     * 统计用户的评论数量
     */
    long countByAuthorAndStatus(User author, Comment.CommentStatus status);
    
    /**
     * 查找用户点赞的评论
     */
    @Query("SELECT c FROM Comment c JOIN c.likedByUsers u WHERE u.id = :userId AND c.status = :status")
    Page<Comment> findLikedCommentsByUser(@Param("userId") Long userId, @Param("status") Comment.CommentStatus status, Pageable pageable);
    
    /**
     * 检查用户是否点赞了评论
     */
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Comment c JOIN c.likedByUsers u WHERE c.id = :commentId AND u.id = :userId")
    boolean isLikedByUser(@Param("commentId") Long commentId, @Param("userId") Long userId);
}
