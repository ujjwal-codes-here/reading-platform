package com.readingplatform.reading_platform;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookCollectionRepository extends JpaRepository<BookCollection, Long> {
    List<BookCollection> findByOwner(User owner);
    boolean existsByOwnerAndName(User owner, String name);
}
