-- Initial seed data for Video Games
-- IDs are explicit to avoid relying on identity behavior across Oracle versions
-- Use numeric literals for boolean-like column for Oracle compatibility
INSERT INTO video_games (id, title, price, platform, available) VALUES (1, 'Halo Infinite', 60, 'Xbox', 1);
INSERT INTO video_games (id, title, price, platform, available) VALUES (2, 'God of War', 50, 'PS5', 1);
INSERT INTO video_games (id, title, price, platform, available) VALUES (3, 'Cyberpunk 2077', 40, 'PC', 0);

