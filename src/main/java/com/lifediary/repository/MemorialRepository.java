package com.lifediary.repository;

import com.lifediary.entity.Memorial;
import com.lifediary.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 墓志铭Repository
 */
@Repository
public interface MemorialRepository extends JpaRepository<Memorial, Long> {
    
    /**
     * 根据状态查找墓志铭
     */
    Page<Memorial> findByStatus(Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 根据作者查找墓志铭
     */
    Page<Memorial> findByAuthorAndStatus(User author, Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 查找推荐的墓志铭
     */
    Page<Memorial> findByIsFeaturedTrueAndStatus(Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 根据标签查找墓志铭
     */
    @Query("SELECT m FROM Memorial m WHERE :tag MEMBER OF m.tags AND m.status = :status")
    Page<Memorial> findByTagAndStatus(@Param("tag") String tag, @Param("status") Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 搜索墓志铭
     */
    @Query("SELECT m FROM Memorial m WHERE " +
           "m.status = :status AND " +
           "(LOWER(m.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(m.content) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(m.summary) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Memorial> searchMemorials(@Param("keyword") String keyword, @Param("status") Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 查找热门墓志铭（按点赞数排序）
     */
    @Query("SELECT m FROM Memorial m WHERE m.status = :status ORDER BY m.likeCount DESC, m.viewCount DESC")
    Page<Memorial> findPopularMemorials(@Param("status") Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 查找最新墓志铭
     */
    @Query("SELECT m FROM Memorial m WHERE m.status = :status ORDER BY m.createdAt DESC")
    Page<Memorial> findLatestMemorials(@Param("status") Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 统计用户的墓志铭数量
     */
    long countByAuthorAndStatus(User author, Memorial.MemorialStatus status);
    
    /**
     * 统计用户的总点赞数
     */
    @Query("SELECT COALESCE(SUM(m.likeCount), 0) FROM Memorial m WHERE m.author = :author AND m.status = :status")
    long sumLikeCountByAuthorAndStatus(@Param("author") User author, @Param("status") Memorial.MemorialStatus status);
    
    /**
     * 查找用户点赞的墓志铭
     */
    @Query("SELECT m FROM Memorial m JOIN m.likedByUsers u WHERE u.id = :userId AND m.status = :status")
    Page<Memorial> findLikedMemorialsByUser(@Param("userId") Long userId, @Param("status") Memorial.MemorialStatus status, Pageable pageable);
    
    /**
     * 检查用户是否点赞了墓志铭
     */
    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END FROM Memorial m JOIN m.likedByUsers u WHERE m.id = :memorialId AND u.id = :userId")
    boolean isLikedByUser(@Param("memorialId") Long memorialId, @Param("userId") Long userId);
}
