-- V0003__insert_sample_data.sql

-- Insert users
INSERT INTO user (name) VALUES ('Alice');
INSERT INTO user (name) VALUES ('Bob');
INSERT INTO user (name) VALUES ('Charlie');
INSERT INTO user (name) VALUES ('Diana');
INSERT INTO user (name) VALUES ('Eve');

-- Insert borrows
-- 3 ongoing borrows (return_in in future, returned_at NULL)
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (1, 1, NOW() - INTERVAL 2 DAY, NOW() + INTERVAL 5 DAY, NULL);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (2, 2, NOW() - INTERVAL 1 DAY, NOW() + INTERVAL 10 DAY, NULL);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (3, 3, NOW() - INTERVAL 3 DAY, NOW() + INTERVAL 2 DAY, NULL);

-- 4 completed on time (returned_at <= return_in)
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (4, 1, NOW() - INTERVAL 15 DAY, NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 11 DAY);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (5, 2, NOW() - INTERVAL 20 DAY, NOW() - INTERVAL 15 DAY, NOW() - INTERVAL 15 DAY);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (6, 3, NOW() - INTERVAL 12 DAY, NOW() - INTERVAL 7 DAY, NOW() - INTERVAL 7 DAY);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (7, 4, NOW() - INTERVAL 8 DAY, NOW() - INTERVAL 3 DAY, NOW() - INTERVAL 3 DAY);

-- 4 completed late (returned_at > return_in)
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (8, 4, NOW() - INTERVAL 30 DAY, NOW() - INTERVAL 25 DAY, NOW() - INTERVAL 20 DAY);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (9, 5, NOW() - INTERVAL 18 DAY, NOW() - INTERVAL 13 DAY, NOW() - INTERVAL 10 DAY);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (10, 5, NOW() - INTERVAL 25 DAY, NOW() - INTERVAL 20 DAY, NOW() - INTERVAL 15 DAY);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (11, 1, NOW() - INTERVAL 22 DAY, NOW() - INTERVAL 17 DAY, NOW() - INTERVAL 12 DAY);

-- 4 never returned (return_in in past, returned_at NULL)
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (12, 2, NOW() - INTERVAL 40 DAY, NOW() - INTERVAL 30 DAY, NULL);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (13, 3, NOW() - INTERVAL 35 DAY, NOW() - INTERVAL 25 DAY, NULL);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (14, 4, NOW() - INTERVAL 28 DAY, NOW() - INTERVAL 18 DAY, NULL);
INSERT INTO borrow (book_id, user_id, loaned_at, return_in, returned_at)
VALUES (15, 5, NOW() - INTERVAL 21 DAY, NOW() - INTERVAL 11 DAY, NULL);