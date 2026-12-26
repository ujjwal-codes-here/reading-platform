package com.readingplatform.reading_platform;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "collections",   uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "name"}))
public class BookCollection {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User owner;

    @OneToMany(mappedBy = "collection", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CollectionBook> items = new ArrayList<>();

    public void addBook(Book book) {
        CollectionBook cb = new CollectionBook();
        cb.setId(new CollectionBookId(this.getId(), book.getId()));
        cb.setCollection(this);
        cb.setBook(book);
        items.add(cb);
    }

    public boolean containsBook(Book book) {
        return items.stream().anyMatch(i -> i.getBook().getId().equals(book.getId()));
    }

    public void removeBook(Book book) {
        items.removeIf(i -> i.getBook().getId().equals(book.getId()));
    }
    
    public List<CollectionBook> getItems() {
        return items;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    //getters and setters
}
