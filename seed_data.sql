-- Тестові дані для інформаційної системи управління гуртожитком
-- Пароль для всіх тестових акаунтів: password123 (BCrypt hash)

INSERT INTO users (full_name, email, password_hash, phone, role) VALUES
('Коваленко Олена Петрівна', 'admin@dorm.edu.ua', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '+380501112233', 'ADMIN'),
('Травінський Станіслав Андрійович', 's.travinskyi@student.edu.ua', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '+380672223344', 'STUDENT'),
('Мельник Андрій Васильович', 'a.melnyk@student.edu.ua', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '+380933334455', 'STUDENT'),
('Бондар Ірина Ігорівна', 'i.bondar@student.edu.ua', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '+380974445566', 'STUDENT'),
('Сидоренко Віктор Миколайович', 'v.sydorenko@dorm.edu.ua', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', '+380505556677', 'TECHNICIAN')
ON CONFLICT (email) DO NOTHING;

INSERT INTO rooms (room_number, floor, capacity, status) VALUES
('204', 2, 2, 'AVAILABLE'),
('305', 3, 2, 'OCCUPIED'),
('306', 3, 3, 'AVAILABLE'),
('401', 4, 2, 'MAINTENANCE')
ON CONFLICT (room_number) DO NOTHING;

INSERT INTO residencies (student_id, room_id, check_in_date, check_out_date, is_active) VALUES
(2, 2, '2026-09-01', NULL, TRUE),
(3, 2, '2026-09-01', NULL, TRUE),
(4, 1, '2026-09-02', NULL, TRUE);

INSERT INTO inventory_items (room_id, item_name, inventory_number, condition) VALUES
(2, 'Ліжко односпальне', 'INV-305-01', 'GOOD'),
(2, 'Стіл письмовий', 'INV-305-02', 'GOOD'),
(2, 'Шафа дводверна', 'INV-305-03', 'NEEDS_REPAIR'),
(1, 'Холодильник компактний', 'INV-204-01', 'GOOD')
ON CONFLICT (inventory_number) DO NOTHING;

INSERT INTO maintenance_tickets (room_id, student_id, technician_id, category, description, status) VALUES
(2, 2, 5, 'Сантехніка', 'Протікає змішувач у ванній кімнаті', 'IN_PROGRESS'),
(1, 4, NULL, 'Електрика', 'Не працює розетка біля вікна', 'NEW'),
(2, 3, 5, 'Меблі', 'Потрібно відрегулювати петлі шафи', 'COMPLETED');

INSERT INTO announcements (author_id, title, content, target_floor) VALUES
(1, 'Планове відключення води', '26 листопада з 09:00 до 14:00 на 3-му поверсі буде відключено гарячу воду.', 3),
(1, 'Збір мешканців гуртожитку', 'Загальні збори відбудуться у п''ятницю о 18:00 в актовій залі.', NULL);
