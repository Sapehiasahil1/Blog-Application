package com.example.BlogApplicationProject.repository;

import com.example.BlogApplicationProject.entity.Post;
import com.example.BlogApplicationProject.entity.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {

    @Query("SELECT DISTINCT p FROM Post p LEFT JOIN p.tags t " +
            "WHERE LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.author) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(t.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Post> findPostsByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT p FROM Post p WHERE p.author IN :authors")
    Page<Post> findPostsByAuthors(@Param("authors") List<String> authors, Pageable pageable);

    @Query("SELECT DISTINCT p.author FROM Post p")
    List<String> findAllAuthors();

    @Query("SELECT DISTINCT p FROM Post p JOIN p.tags t WHERE t IN :tags")
    Page<Post> findPostsByTags(@Param("tags") List<Tag> tags, Pageable pageable);

    @Query("SELECT DISTINCT p FROM Post p JOIN p.tags t WHERE t IN :tags AND p.author IN :authors")
    Page<Post> findPostsByTagsAndAuthors(@Param("tags") List<Tag> tags,@Param("authors") List<String> authors, Pageable pageable);

    @Query("SELECT DISTINCT p FROM Post p LEFT JOIN p.tags t " +
            "WHERE (LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(p.author) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(t.name) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND t IN :tags AND p.author IN :authors")
    Page<Post> findPostsByKeywordAndTagsAndAuthors(
            @Param("keyword") String keyword,
            @Param("tags") List<Tag> tags,
            @Param("authors") List<String> authors,
            Pageable pageable);

    @Query("SELECT DISTINCT p FROM Post p LEFT JOIN p.tags t " +
            "WHERE (LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(p.author) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(t.name) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND p.author IN :authors")
    Page<Post> findPostsByKeywordAndAuthors(
            @Param("keyword") String keyword,
            @Param("authors") List<String> authors,
            Pageable pageable);

    @Query("SELECT DISTINCT p FROM Post p LEFT JOIN p.tags t " +
            "WHERE (LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(p.author) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "   OR LOWER(t.name) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND t IN :tags")
    Page<Post> findPostsByKeywordAndTags(
            @Param("keyword") String keyword,
            @Param("tags") List<Tag> tags,
            Pageable pageable);
}
