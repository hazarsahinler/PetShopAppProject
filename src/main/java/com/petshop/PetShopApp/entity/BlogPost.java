package com.petshop.PetShopApp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "blog_posts")
@Getter
@Setter
public class BlogPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Lob
    @Column(nullable = false)
    private String content;

    private String imageUrl;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    // Her blog yazısının bir yazarı (User) vardır.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private User author;

    @PrePersist // Bu nesne veritabanına ilk kez kaydedilmeden hemen önce bu metodu çalıştır.
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
