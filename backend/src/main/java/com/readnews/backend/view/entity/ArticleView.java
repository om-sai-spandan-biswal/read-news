package com.readnews.backend.view.entity;

import com.readnews.backend.article.entity.Article;
import com.readnews.backend.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "article_views",
        indexes = {
                @Index(
                        name = "idx_article_view_article",
                        columnList = "article_id"
                ),
                @Index(
                        name = "idx_article_view_client",
                        columnList = "client_id"
                ),
                @Index(
                        name = "idx_article_view_created_at",
                        columnList = "created_at"
                )
        }
)
public class ArticleView extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @Column(name = "client_id", nullable = false, length = 100)
    private String clientId;
}
