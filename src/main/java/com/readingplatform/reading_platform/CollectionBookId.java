package com.readingplatform.reading_platform;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CollectionBookId implements Serializable {
    
    private Long collectionId;
    private Long bookId;

    public CollectionBookId() {}

    public CollectionBookId(Long collectionId, Long bookId) {
        this.collectionId = collectionId;
        this.bookId = bookId;
    }

    // getters and setters

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CollectionBookId that)) return false;
        return Objects.equals(collectionId, that.collectionId)
        && Objects.equals(bookId, that.bookId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(collectionId, bookId);
    }
}
