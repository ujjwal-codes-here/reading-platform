-- docs/schema-draft.sql  (create this file in your repo)
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE collections (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    UNIQUE (user_id, name)
);

CREATE TABLE collection_book (
    collection_id BIGINT NOT NULL,
    book_id BIGINT NOT NULL,
    added_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (collection_id, book_id),
    FOREIGN KEY (collection_id) REFERENCES collections(id),
    FOREIGN KEY (book_id) REFERENCES book(id)
);

INSERT INTO users (username, email, password_hash, created_at) VALUES
('Ujjwal', 'ujjwal@gmail.com', 'pass1', CURRENT_TIMESTAMP),
('Vijay', 'vijay@gmail.com', 'pass2', CURRENT_TIMESTAMP);

INSERT INTO collections (user_id, name, description, created_at) VALUES
(1, 'Classics', 'My favourite classics', CURRENT_TIMESTAMP),
(2, 'Weekend Reads', 'Short reads for weekends', CURRENT_TIMESTAMP);

INSERT INTO collection_book (collection_id, book_id, added_at) VALUES
(1, 1, CURRENT_TIMESTAMP),
(1, 3, CURRENT_TIMESTAMP),
(2, 7, CURRENT_TIMESTAMP),
(2, 3, CURRENT_TIMESTAMP);
