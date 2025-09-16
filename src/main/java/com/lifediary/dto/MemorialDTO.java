package com.lifediary.dto;

import com.lifediary.entity.Memorial;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 墓志铭DTO
 */
@Data
public class MemorialDTO {
    
    private Long id;
    
    @NotBlank(message = "标题不能为空")
    @Size(max = 100, message = "标题长度不能超过100个字符")
    private String title;
    
    @NotBlank(message = "内容不能为空")
    @Size(max = 2000, message = "内容长度不能超过2000个字符")
    private String content;
    
    @Size(max = 500, message = "摘要长度不能超过500个字符")
    private String summary;
    
    private String imageUrl;
    
    private Memorial.MemorialStatus status;
    
    private Integer viewCount;
    
    private Integer likeCount;
    
    private Integer commentCount;
    
    private Boolean isFeatured;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // 作者信息
    private UserInfoDTO author;
    
    // 评论列表
    private List<CommentDTO> comments;
    
    // 标签列表
    private List<String> tags;
    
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
    
    /**
     * 评论DTO
     */
    @Data
    public static class CommentDTO {
        private Long id;
        private String content;
        private Integer likeCount;
        private LocalDateTime createdAt;
        private UserInfoDTO author;
        private List<CommentDTO> replies;
    }
}
