package com.lifediary.controller;

import com.lifediary.dto.MemorialDTO;
import com.lifediary.entity.Memorial;
import com.lifediary.entity.User;
import com.lifediary.service.MemorialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 墓志铭控制器
 */
@RestController
@RequestMapping("/memorials")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class MemorialController {
    
    private final MemorialService memorialService;
    
    /**
     * 创建墓志铭
     */
    @PostMapping
    public ResponseEntity<MemorialDTO> createMemorial(
            @Valid @RequestBody MemorialDTO memorialDTO,
            @AuthenticationPrincipal User currentUser) {
        log.info("创建墓志铭请求，用户：{}", currentUser.getUsername());
        
        MemorialDTO createdMemorial = memorialService.createMemorial(memorialDTO, currentUser);
        return ResponseEntity.ok(createdMemorial);
    }
    
    /**
     * 更新墓志铭
     */
    @PutMapping("/{id}")
    public ResponseEntity<MemorialDTO> updateMemorial(
            @PathVariable Long id,
            @Valid @RequestBody MemorialDTO memorialDTO,
            @AuthenticationPrincipal User currentUser) {
        log.info("更新墓志铭请求，ID：{}，用户：{}", id, currentUser.getUsername());
        
        MemorialDTO updatedMemorial = memorialService.updateMemorial(id, memorialDTO, currentUser);
        return ResponseEntity.ok(updatedMemorial);
    }
    
    /**
     * 删除墓志铭
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMemorial(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        log.info("删除墓志铭请求，ID：{}，用户：{}", id, currentUser.getUsername());
        
        memorialService.deleteMemorial(id, currentUser);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 获取墓志铭详情
     */
    @GetMapping("/{id}")
    public ResponseEntity<MemorialDTO> getMemorialById(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取墓志铭详情请求，ID：{}", id);
        
        MemorialDTO memorial = memorialService.getMemorialById(id, currentUser);
        return ResponseEntity.ok(memorial);
    }
    
    /**
     * 获取墓志铭列表
     */
    @GetMapping
    public ResponseEntity<Page<MemorialDTO>> getMemorials(
            @RequestParam(defaultValue = "PUBLISHED") Memorial.MemorialStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取墓志铭列表请求，状态：{}，页码：{}，大小：{}", status, page, size);
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<MemorialDTO> memorials = memorialService.getMemorials(status, pageable, currentUser);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 获取热门墓志铭
     */
    @GetMapping("/popular")
    public ResponseEntity<Page<MemorialDTO>> getPopularMemorials(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取热门墓志铭请求，页码：{}，大小：{}", page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<MemorialDTO> memorials = memorialService.getPopularMemorials(pageable, currentUser);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 获取最新墓志铭
     */
    @GetMapping("/latest")
    public ResponseEntity<Page<MemorialDTO>> getLatestMemorials(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取最新墓志铭请求，页码：{}，大小：{}", page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<MemorialDTO> memorials = memorialService.getLatestMemorials(pageable, currentUser);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 获取推荐墓志铭
     */
    @GetMapping("/featured")
    public ResponseEntity<Page<MemorialDTO>> getFeaturedMemorials(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取推荐墓志铭请求，页码：{}，大小：{}", page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<MemorialDTO> memorials = memorialService.getFeaturedMemorials(pageable, currentUser);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 搜索墓志铭
     */
    @GetMapping("/search")
    public ResponseEntity<Page<MemorialDTO>> searchMemorials(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("搜索墓志铭请求，关键词：{}，页码：{}，大小：{}", keyword, page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<MemorialDTO> memorials = memorialService.searchMemorials(keyword, pageable, currentUser);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 根据标签获取墓志铭
     */
    @GetMapping("/tag/{tag}")
    public ResponseEntity<Page<MemorialDTO>> getMemorialsByTag(
            @PathVariable String tag,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("根据标签获取墓志铭请求，标签：{}，页码：{}，大小：{}", tag, page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<MemorialDTO> memorials = memorialService.getMemorialsByTag(tag, pageable, currentUser);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 根据作者获取墓志铭
     */
    @GetMapping("/author/{authorId}")
    public ResponseEntity<Page<MemorialDTO>> getMemorialsByAuthor(
            @PathVariable Long authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("根据作者获取墓志铭请求，作者ID：{}，页码：{}，大小：{}", authorId, page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<MemorialDTO> memorials = memorialService.getMemorialsByAuthor(authorId, pageable, currentUser);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 获取用户点赞的墓志铭
     */
    @GetMapping("/liked")
    public ResponseEntity<Page<MemorialDTO>> getLikedMemorials(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @AuthenticationPrincipal User currentUser) {
        log.info("获取用户点赞的墓志铭请求，用户：{}，页码：{}，大小：{}", currentUser.getUsername(), page, size);
        
        Pageable pageable = PageRequest.of(page, size);
        Page<MemorialDTO> memorials = memorialService.getLikedMemorials(currentUser, pageable);
        return ResponseEntity.ok(memorials);
    }
    
    /**
     * 点赞/取消点赞墓志铭
     */
    @PostMapping("/{id}/like")
    public ResponseEntity<MemorialDTO> toggleLike(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser) {
        log.info("切换墓志铭点赞状态请求，墓志铭ID：{}，用户：{}", id, currentUser.getUsername());
        
        MemorialDTO memorial = memorialService.toggleLike(id, currentUser);
        return ResponseEntity.ok(memorial);
    }
    
    /**
     * 获取所有标签
     */
    @GetMapping("/tags")
    public ResponseEntity<List<String>> getAllTags() {
        log.info("获取所有标签请求");
        
        List<String> tags = memorialService.getAllTags();
        return ResponseEntity.ok(tags);
    }
    
    /**
     * 获取热门标签
     */
    @GetMapping("/tags/popular")
    public ResponseEntity<List<String>> getPopularTags(
            @RequestParam(defaultValue = "10") int limit) {
        log.info("获取热门标签请求，限制：{}", limit);
        
        List<String> tags = memorialService.getPopularTags(limit);
        return ResponseEntity.ok(tags);
    }
}
