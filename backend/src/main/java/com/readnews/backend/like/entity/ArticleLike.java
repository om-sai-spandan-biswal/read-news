package com.readnews.backend.like.entity;

import com.readnews.backend.article.entity.Article;
import com.readnews.backend.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "article_likes",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_article_like",
                        columnNames = {"article_id", "client_id"}
                )
        },
        indexes = {
                @Index(
                        name = "idx_article_like_article",
                        columnList = "article_id"
                )
        }
)
public class ArticleLike extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @Column(name = "client_id", nullable = false, length = 100)
    private String clientId;
}
