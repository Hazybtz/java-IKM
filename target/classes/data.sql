-- data.sql
INSERT INTO authors (name, birth_year) VALUES
('Лев Толстой', 1828),
('Федор Достоевский', 1821),
('Антон Чехов', 1860);

INSERT INTO genres (name) VALUES
('Роман'),
('Рассказ'),
('Драма');

INSERT INTO books (title, author_id, genre_id, publication_year) VALUES
('Война и мир', 1, 1, 1869),
('Преступление и наказание', 2, 1, 1866),
('Вишневый сад', 3, 3, 1904);