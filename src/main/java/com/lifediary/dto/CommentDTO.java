package com.lifediary.dto;

import com.lifediary.entity.Comment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 评论DTO
 */
@Data
public class CommentDTO {
    
    private Long id;
    
    @NotBlank(message = "评论内容不能为空")
    @Size(max = 500, message = "评论内容长度不能超过500个字符")
    private String content;
    
    private Comment.CommentStatus status;
    
    private Integer likeCount;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // 作者信息
    private UserInfoDTO author;
    
    // 父评论ID
    private Long parentId;
    
    // 子评论列表
    private List<CommentDTO> replies;
    
    // 是否已点赞
    private Boolean isLiked;
    
    /**
     * 用户信息DTO（简化版）
     */
    @Data
    public static class UserInfoDTO {
        private Long id;
        private String username;
        private String nickname;
        private String avatarUrl;
    }
}
