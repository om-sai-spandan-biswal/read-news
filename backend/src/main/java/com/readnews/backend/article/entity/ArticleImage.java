package com.readnews.backend.article.entity;

import com.readnews.backend.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "article_images",
        indexes = {
                @Index(
                        name = "idx_article_image_article",
                        columnList = "article_id"
                )
        }
)
public class ArticleImage extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @Column(nullable = false, length = 500)
    private String imageUrl;

    @Column(length = 300)
    private String altText;
}
