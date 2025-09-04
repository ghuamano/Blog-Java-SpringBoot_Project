INSERT INTO authors (firstname, lastname, email)
VALUES
    ('John', 'Doe', 'doe@example.it'),
    ('Jane', 'Smith', 'smith@example.it');


INSERT INTO posts (title, body, publish_date, author_id)
SELECT
    'First Post', 'This is the body of the first post', NULL, id
fROM authors
WHERE firstname = 'John' AND lastname = 'Doe';

INSERT INTO posts (title, body, publish_date, author_id)
SELECT
    'Second Post', 'This is the body of the second post', NULL, id
FROM authors
WHERE firstname = 'Jane' AND lastname = 'Smith';

INSERT INTO comments (email, body, date, post_id)
SELECT
    'comment1@coment.it', 'This is the first comment', NULL, id
FROM posts
WHERE title = 'First Post';

INSERT INTO comments (email, body, date, post_id)
SELECT
    'comment2@coment.it', 'This is the second comment', NULL, id
FROM posts
WHERE title = 'Second Post';

INSERT INTO comments (email, body, date, post_id)
SELECT
    'comment3@coment.it', 'This is the third comment', NULL, id
FROM posts
WHERE title = 'First Post';