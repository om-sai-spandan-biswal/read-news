package com.readnews.backend.view.repository;

import com.readnews.backend.view.entity.ArticleView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BaseEntityRepository extends JpaRepository<ArticleView, Long> {
}