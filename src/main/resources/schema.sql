CREATE TABLE authors (
                         id BIGSERIAL PRIMARY KEY,
                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,
                         birth_date DATE
);

CREATE TABLE publishers (
                            id BIGSERIAL PRIMARY KEY,
                            name VARCHAR(200) NOT NULL,
                            address TEXT
);

CREATE TABLE genres (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE books (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(300) NOT NULL,
                       isbn VARCHAR(20) UNIQUE,
                       publication_year INTEGER CHECK (publication_year > 0),
                       author_id BIGINT REFERENCES authors(id) ON DELETE SET NULL,
                       publisher_id BIGINT REFERENCES publishers(id) ON DELETE SET NULL,
                       genre_id BIGINT REFERENCES genres(id) ON DELETE SET NULL
);

CREATE TABLE members (
                         id BIGSERIAL PRIMARY KEY,
                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,
                         email VARCHAR(255) UNIQUE NOT NULL,
                         phone VARCHAR(20),
                         address TEXT
);

CREATE TABLE employees (
                           id BIGSERIAL PRIMARY KEY,
                           first_name VARCHAR(100) NOT NULL,
                           last_name VARCHAR(100) NOT NULL,
                           position VARCHAR(100),
                           email VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE loans (
                       id BIGSERIAL PRIMARY KEY,
                       book_id BIGINT NOT NULL REFERENCES books(id) ON DELETE CASCADE,
                       member_id BIGINT NOT NULL REFERENCES members(id) ON DELETE CASCADE,
                       loan_date DATE NOT NULL,
                       due_date DATE NOT NULL,
                       return_date DATE,
                       employee_id BIGINT REFERENCES employees(id) ON DELETE SET NULL -- Кто выдал
);

CREATE TABLE reservations (
                              id BIGSERIAL PRIMARY KEY,
                              book_id BIGINT NOT NULL REFERENCES books(id) ON DELETE CASCADE,
                              member_id BIGINT NOT NULL REFERENCES members(id) ON DELETE CASCADE,
                              reservation_date DATE NOT NULL,
                              expiry_date DATE NOT NULL,
                              status VARCHAR(20) DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'EXPIRED', 'FULFILLED'))
);

CREATE INDEX idx_books_author ON books(author_id);
CREATE INDEX idx_books_publisher ON books(publisher_id);
CREATE INDEX idx_books_genre ON books(genre_id);
CREATE INDEX idx_loans_book ON loans(book_id);
CREATE INDEX idx_loans_member ON loans(member_id);
CREATE INDEX idx_reservations_book ON reservations(book_id);
CREATE INDEX idx_reservations_member ON reservations(member_id);