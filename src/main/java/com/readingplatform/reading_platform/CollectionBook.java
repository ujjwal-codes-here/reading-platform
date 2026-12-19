package com.readingplatform.reading_platform;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "collection_book")
public class CollectionBook {

    @EmbeddedId
    private CollectionBookId id = new CollectionBookId();
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("collectionId")
    @JoinColumn(name = "collection_id")
    private BookCollection collection;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("bookId")
    @JoinColumn(name = "book_id")
    private Book book;

    @Column(name = "added_at", nullable = false)
    private LocalDateTime addedAt = LocalDateTime.now();

    // getters and setters
    public CollectionBookId getId() {
        return id;
    }

    public void setId(CollectionBookId id) {
        this.id = id;
    }

    public BookCollection getCollection() {
        return collection;
    }

    public void setCollection(BookCollection collection) {
        this.collection = collection;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }
}
