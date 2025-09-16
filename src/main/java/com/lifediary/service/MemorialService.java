package com.lifediary.service;

import com.lifediary.dto.MemorialDTO;
import com.lifediary.entity.Memorial;
import com.lifediary.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 墓志铭服务接口
 */
public interface MemorialService {
    
    /**
     * 创建墓志铭
     */
    MemorialDTO createMemorial(MemorialDTO memorialDTO, User author);
    
    /**
     * 更新墓志铭
     */
    MemorialDTO updateMemorial(Long id, MemorialDTO memorialDTO, User author);
    
    /**
     * 删除墓志铭
     */
    void deleteMemorial(Long id, User author);
    
    /**
     * 根据ID获取墓志铭
     */
    MemorialDTO getMemorialById(Long id, User currentUser);
    
    /**
     * 获取墓志铭列表
     */
    Page<MemorialDTO> getMemorials(Memorial.MemorialStatus status, Pageable pageable, User currentUser);
    
    /**
     * 获取热门墓志铭
     */
    Page<MemorialDTO> getPopularMemorials(Pageable pageable, User currentUser);
    
    /**
     * 获取最新墓志铭
     */
    Page<MemorialDTO> getLatestMemorials(Pageable pageable, User currentUser);
    
    /**
     * 获取推荐墓志铭
     */
    Page<MemorialDTO> getFeaturedMemorials(Pageable pageable, User currentUser);
    
    /**
     * 搜索墓志铭
     */
    Page<MemorialDTO> searchMemorials(String keyword, Pageable pageable, User currentUser);
    
    /**
     * 根据标签获取墓志铭
     */
    Page<MemorialDTO> getMemorialsByTag(String tag, Pageable pageable, User currentUser);
    
    /**
     * 根据作者获取墓志铭
     */
    Page<MemorialDTO> getMemorialsByAuthor(Long authorId, Pageable pageable, User currentUser);
    
    /**
     * 获取用户点赞的墓志铭
     */
    Page<MemorialDTO> getLikedMemorials(User user, Pageable pageable);
    
    /**
     * 点赞/取消点赞墓志铭
     */
    MemorialDTO toggleLike(Long memorialId, User user);
    
    /**
     * 增加浏览量
     */
    void incrementViewCount(Long memorialId);
    
    /**
     * 获取所有标签
     */
    List<String> getAllTags();
    
    /**
     * 获取热门标签
     */
    List<String> getPopularTags(int limit);
}
