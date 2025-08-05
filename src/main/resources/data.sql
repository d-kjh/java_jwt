INSERT INTO `items` (`id`, `name`, `img_path`, `price`, `discount_per`, `created`) VALUES
(1, 'Loopy', '001.jpg', 10000, 5, '2025-07-07 16:02:12'),
(2, 'HanGyoDong', '002.jpg', 10000, 10, '2025-07-07 16:02:12'),
(3, 'Protector', '003.jpg', 10000, 15, '2025-07-07 16:02:12'),
(4, 'Seedee', '004.jpg', 200, 20, '2025-07-07 16:02:12'),
(5, 'Dumboz', '005.jpg', 2500, 25, '2025-07-07 16:02:12'),
(6, 'prince', '006.jpg', 100000000, 10, '2025-07-07 16:02:12'),
(7, 'hangyodong2', '007.jpg', 6000, 90, '2025-07-09 17:26:45'),
(8, 'HanGyoDong3', '008.jpg', 4000, 99, '2025-07-09 17:28:33'),
(9, 'HanGyoDong4', '009.jpg', 3000, 90, '2025-07-09 17:28:45'),
(10, 'HanGyo', '010.jpg', 2000, 90, '2025-07-09 17:31:08'),
(11, 'HanGyo2', '011.jpg', 100, 40, '2025-07-09 17:31:08'),
(12, 'HanGyo3', '012.jpg', 20000, 60, '2025-07-09 17:31:08'),
(13, 'HanGyo4', '013.jpg', 150, 0, '2025-07-09 17:31:08'),
(14, 'GyoDong', '014.jpg', 15000, 99, '2025-07-09 17:31:08'),
(15, 'GyoDong2', '015.jpg', 5000, 99, '2025-07-09 17:31:08'),
(16, 'GyoDong3', '016.jpg', 1000, 99, '2025-07-09 17:31:08');

INSERT INTO `members` (`created`, `id`, `login_id`, `name`, `login_pw`) VALUES
('2025-08-01 14:18:41.000000', 9, 'jimi', '류지민', '$2a$10$pZInC16PL/rLhznjVujiN.2L.41eKV9bOPkyoV8sbGPvsKZx6q7p.'),
('2025-08-01 14:42:28.000000', 10, 'inha', '박인하', '$2a$10$Sc3Vuy/khmGzwzZSVu3YnO.m44Uh.paOmCaNm9h/K7.2KsQOvjPci'),
('2025-08-05 16:41:16.113947', 11, 'juju', 'juju', '$2a$10$BRsbX9S2nNtSx13V0pmgO.OjCimiiLBru3uYjCM5MQKijZXporxQa');

INSERT INTO `members_roles` (`members_id`, `role_name`) VALUES
(11, 'ROLE_USER_1'),
(9, 'ROLE_USER_1'),
(9, 'ROLE_USER_2'),
(10, 'ROLE_USER_2');