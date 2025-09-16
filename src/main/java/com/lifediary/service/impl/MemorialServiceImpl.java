package com.lifediary.service.impl;

import com.lifediary.dto.MemorialDTO;
import com.lifediary.entity.Memorial;
import com.lifediary.entity.User;
import com.lifediary.repository.MemorialRepository;
import com.lifediary.service.MemorialService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 墓志铭服务实现类
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MemorialServiceImpl implements MemorialService {
    
    private final MemorialRepository memorialRepository;
    
    @Override
    public MemorialDTO createMemorial(MemorialDTO memorialDTO, User author) {
        log.info("创建墓志铭，作者：{}", author.getUsername());
        
        Memorial memorial = new Memorial();
        memorial.setTitle(memorialDTO.getTitle());
        memorial.setContent(memorialDTO.getContent());
        memorial.setSummary(memorialDTO.getSummary());
        memorial.setImageUrl(memorialDTO.getImageUrl());
        memorial.setStatus(Memorial.MemorialStatus.PUBLISHED);
        memorial.setAuthor(author);
        memorial.setTags(memorialDTO.getTags());
        
        Memorial savedMemorial = memorialRepository.save(memorial);
        log.info("墓志铭创建成功，ID：{}", savedMemorial.getId());
        
        return convertToDTO(savedMemorial, author);
    }
    
    @Override
    public MemorialDTO updateMemorial(Long id, MemorialDTO memorialDTO, User author) {
        log.info("更新墓志铭，ID：{}，作者：{}", id, author.getUsername());
        
        Memorial memorial = memorialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("墓志铭不存在"));
        
        if (!memorial.getAuthor().getId().equals(author.getId())) {
            throw new RuntimeException("无权限修改此墓志铭");
        }
        
        memorial.setTitle(memorialDTO.getTitle());
        memorial.setContent(memorialDTO.getContent());
        memorial.setSummary(memorialDTO.getSummary());
        memorial.setImageUrl(memorialDTO.getImageUrl());
        memorial.setTags(memorialDTO.getTags());
        
        Memorial updatedMemorial = memorialRepository.save(memorial);
        log.info("墓志铭更新成功，ID：{}", updatedMemorial.getId());
        
        return convertToDTO(updatedMemorial, author);
    }
    
    @Override
    public void deleteMemorial(Long id, User author) {
        log.info("删除墓志铭，ID：{}，作者：{}", id, author.getUsername());
        
        Memorial memorial = memorialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("墓志铭不存在"));
        
        if (!memorial.getAuthor().getId().equals(author.getId())) {
            throw new RuntimeException("无权限删除此墓志铭");
        }
        
        memorial.setStatus(Memorial.MemorialStatus.DELETED);
        memorialRepository.save(memorial);
        log.info("墓志铭删除成功，ID：{}", id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public MemorialDTO getMemorialById(Long id, User currentUser) {
        log.info("获取墓志铭详情，ID：{}", id);
        
        Memorial memorial = memorialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("墓志铭不存在"));
        
        if (memorial.getStatus() != Memorial.MemorialStatus.PUBLISHED) {
            if (currentUser == null || !memorial.getAuthor().getId().equals(currentUser.getId())) {
                throw new RuntimeException("墓志铭不存在");
            }
        }
        
        // 增加浏览量
        memorial.incrementViewCount();
        memorialRepository.save(memorial);
        
        return convertToDTO(memorial, currentUser);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> getMemorials(Memorial.MemorialStatus status, Pageable pageable, User currentUser) {
        log.info("获取墓志铭列表，状态：{}", status);
        
        Page<Memorial> memorials = memorialRepository.findByStatus(status, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, currentUser));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> getPopularMemorials(Pageable pageable, User currentUser) {
        log.info("获取热门墓志铭列表");
        
        Page<Memorial> memorials = memorialRepository.findPopularMemorials(Memorial.MemorialStatus.PUBLISHED, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, currentUser));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> getLatestMemorials(Pageable pageable, User currentUser) {
        log.info("获取最新墓志铭列表");
        
        Page<Memorial> memorials = memorialRepository.findLatestMemorials(Memorial.MemorialStatus.PUBLISHED, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, currentUser));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> getFeaturedMemorials(Pageable pageable, User currentUser) {
        log.info("获取推荐墓志铭列表");
        
        Page<Memorial> memorials = memorialRepository.findByIsFeaturedTrueAndStatus(Memorial.MemorialStatus.PUBLISHED, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, currentUser));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> searchMemorials(String keyword, Pageable pageable, User currentUser) {
        log.info("搜索墓志铭，关键词：{}", keyword);
        
        Page<Memorial> memorials = memorialRepository.searchMemorials(keyword, Memorial.MemorialStatus.PUBLISHED, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, currentUser));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> getMemorialsByTag(String tag, Pageable pageable, User currentUser) {
        log.info("根据标签获取墓志铭，标签：{}", tag);
        
        Page<Memorial> memorials = memorialRepository.findByTagAndStatus(tag, Memorial.MemorialStatus.PUBLISHED, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, currentUser));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> getMemorialsByAuthor(Long authorId, Pageable pageable, User currentUser) {
        log.info("根据作者获取墓志铭，作者ID：{}", authorId);
        
        User author = new User();
        author.setId(authorId);
        Page<Memorial> memorials = memorialRepository.findByAuthorAndStatus(author, Memorial.MemorialStatus.PUBLISHED, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, currentUser));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<MemorialDTO> getLikedMemorials(User user, Pageable pageable) {
        log.info("获取用户点赞的墓志铭，用户：{}", user.getUsername());
        
        Page<Memorial> memorials = memorialRepository.findLikedMemorialsByUser(user.getId(), Memorial.MemorialStatus.PUBLISHED, pageable);
        return memorials.map(memorial -> convertToDTO(memorial, user));
    }
    
    @Override
    public MemorialDTO toggleLike(Long memorialId, User user) {
        log.info("切换墓志铭点赞状态，墓志铭ID：{}，用户：{}", memorialId, user.getUsername());
        
        Memorial memorial = memorialRepository.findById(memorialId)
                .orElseThrow(() -> new RuntimeException("墓志铭不存在"));
        
        boolean isLiked = memorialRepository.isLikedByUser(memorialId, user.getId());
        
        if (isLiked) {
            // 取消点赞
            memorial.getLikedByUsers().removeIf(u -> u.getId().equals(user.getId()));
            memorial.decrementLikeCount();
        } else {
            // 点赞
            memorial.getLikedByUsers().add(user);
            memorial.incrementLikeCount();
        }
        
        Memorial updatedMemorial = memorialRepository.save(memorial);
        log.info("墓志铭点赞状态切换成功，墓志铭ID：{}", memorialId);
        
        return convertToDTO(updatedMemorial, user);
    }
    
    @Override
    public void incrementViewCount(Long memorialId) {
        Memorial memorial = memorialRepository.findById(memorialId)
                .orElseThrow(() -> new RuntimeException("墓志铭不存在"));
        
        memorial.incrementViewCount();
        memorialRepository.save(memorial);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<String> getAllTags() {
        return memorialRepository.findAll().stream()
                .flatMap(memorial -> memorial.getTags().stream())
                .distinct()
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<String> getPopularTags(int limit) {
        return memorialRepository.findAll().stream()
                .flatMap(memorial -> memorial.getTags().stream())
                .collect(Collectors.groupingBy(tag -> tag, Collectors.counting()))
                .entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(limit)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }
    
    /**
     * 转换为DTO
     */
    private MemorialDTO convertToDTO(Memorial memorial, User currentUser) {
        MemorialDTO dto = new MemorialDTO();
        dto.setId(memorial.getId());
        dto.setTitle(memorial.getTitle());
        dto.setContent(memorial.getContent());
        dto.setSummary(memorial.getSummary());
        dto.setImageUrl(memorial.getImageUrl());
        dto.setStatus(memorial.getStatus());
        dto.setViewCount(memorial.getViewCount());
        dto.setLikeCount(memorial.getLikeCount());
        dto.setCommentCount(memorial.getCommentCount());
        dto.setIsFeatured(memorial.getIsFeatured());
        dto.setCreatedAt(memorial.getCreatedAt());
        dto.setUpdatedAt(memorial.getUpdatedAt());
        dto.setTags(memorial.getTags());
        
        // 设置作者信息
        MemorialDTO.UserInfoDTO authorDTO = new MemorialDTO.UserInfoDTO();
        authorDTO.setId(memorial.getAuthor().getId());
        authorDTO.setUsername(memorial.getAuthor().getUsername());
        authorDTO.setNickname(memorial.getAuthor().getNickname());
        authorDTO.setAvatarUrl(memorial.getAuthor().getAvatarUrl());
        dto.setAuthor(authorDTO);
        
        // 设置是否已点赞
        if (currentUser != null) {
            dto.setIsLiked(memorialRepository.isLikedByUser(memorial.getId(), currentUser.getId()));
        } else {
            dto.setIsLiked(false);
        }
        
        return dto;
    }
}
