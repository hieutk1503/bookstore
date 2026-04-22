-- ===========================
-- BHT Bookstore - Seed Data
-- ===========================

-- Account Types
INSERT IGNORE INTO account_types (AccountTypeID, AccountTypeName) VALUES (1, 'Quản trị viên');
INSERT IGNORE INTO account_types (AccountTypeID, AccountTypeName) VALUES (2, 'Nhân viên');
INSERT IGNORE INTO account_types (AccountTypeID, AccountTypeName) VALUES (3, 'Thành viên');

-- Authors
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (1, 'Aoyama Gosho', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (2, 'Nguyễn Nhật Ánh', 'Tác giả Việt Nam');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (3, 'Author Conan Doyle', 'Tác giả Anh');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (4, 'Shinkai Makoto', 'Tác giả Nhật');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (5, 'Tite Kubo', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (6, 'Tô Hoài', 'Tác giả Việt Nam');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (7, 'Eiichiro Oda', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (8, 'ONE', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (9, 'Murata', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (10, 'Gege Akutami', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (11, 'Obata', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (12, 'Masashi Kisimoto', 'Tác giả Nhật Bản');
INSERT IGNORE INTO authors (AuthorID, AuthorName, Note) VALUES (13, 'Fujiko', 'Tác giả Nhật Bản');

-- Categories
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (1, 'Chính trị – Pháp luật');
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (2, 'Khoa học công nghệ – Kinh tế');
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (3, 'Văn học nghệ thuật');
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (4, 'Văn hóa xã hội – Lịch sử');
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (5, 'Giáo trình');
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (6, 'Truyện, tiểu thuyết');
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (7, 'Tâm lý, tâm linh, tôn giáo');
INSERT IGNORE INTO categories (CategoryID, CategoryName) VALUES (8, 'Sách thiếu nhi');

-- Publishes (NXB)
INSERT IGNORE INTO publishes (PublishID, PublishName, Phone, Address, Fax) VALUES (1, 'NXB Kim Đồng', '02839390465', 'TP. Hồ Chí Minh', '');
INSERT IGNORE INTO publishes (PublishID, PublishName, Phone, Address, Fax) VALUES (2, 'NXB Trẻ', '02893316289', 'TP. Hồ Chí Minh', '');
INSERT IGNORE INTO publishes (PublishID, PublishName, Phone, Address, Fax) VALUES (3, 'NXB IPM', '0333193979', '110 Nguyễn Ngọc Nại, Hà Nội', '');
INSERT IGNORE INTO publishes (PublishID, PublishName, Phone, Address, Fax) VALUES (4, 'NXB Đồng Nai', '0933109009', 'TP. Biên Hoà, Đồng Nai', '');

-- Languages (chỉ giữ Tiếng Việt cho gọn)
INSERT IGNORE INTO languages (LanguageID, LanguageName) VALUES ('vi', 'Tiếng Việt');
INSERT IGNORE INTO languages (LanguageID, LanguageName) VALUES ('en', 'Tiếng Anh');
INSERT IGNORE INTO languages (LanguageID, LanguageName) VALUES ('ja', 'Tiếng Nhật');

-- Sliders
INSERT IGNORE INTO sliders (SliderID, SliderName, Description, Thumbnail, Status) VALUES (1, 'Slider 1', 'Mô tả slide 1', '/img/sliders/slider-1.png', 1);
INSERT IGNORE INTO sliders (SliderID, SliderName, Description, Thumbnail, Status) VALUES (2, 'Slider 2', 'Mô tả slide 2', '/img/sliders/slider-2.png', 1);
INSERT IGNORE INTO sliders (SliderID, SliderName, Description, Thumbnail, Status) VALUES (3, 'Slider 3', 'Mô tả slide 3', '/img/sliders/slider-3.jpg', 1);
INSERT IGNORE INTO sliders (SliderID, SliderName, Description, Thumbnail, Status) VALUES (4, 'Slider 4', 'Mô tả slide 4', '/img/sliders/slider-4.jpg', 1);

-- Books
INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042234252', 'Thám Tử Lừng Danh Conan - Tập 99', 'Truyện ngắn', 2022, 200, '176 x 113', 184, '/img/books/conan-tap-99.jpg', 'vi', 20000, 100, 100, 6, 1, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9784041046593', 'Your Name', 'Truyện ngắn', 2016, 0, '130 x 176', 288, '/img/books/your-name.jpg', 'vi', 60000, 100, 100, 6, 3, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9784088802206', 'Naruto tập 72', 'Truyện ngắn', 2021, 0, '117 x 176', 288, '/img/books/naruto-vol-72.jpg', 'vi', 22000, 100, 100, 6, 3, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042212811', 'One Punch Man Tập 1', 'Truyện ngắn', 2018, 0, '117 x 176', 184, '/img/books/opm-1.jpg', 'vi', 18000, 100, 100, 6, 1, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042212819', 'One Punch Man Tập 9', 'Truyện ngắn', 2018, 0, '117 x 176', 184, '/img/books/opm-9.jpg', 'vi', 18000, 100, 100, 6, 1, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042212831', 'Death Note Tập 1', 'Truyện ngắn', 2020, 0, '117 x 176', 184, '/img/books/death-note-1.jpg', 'vi', 35000, 100, 100, 6, 1, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042212840', 'Chú Thuật Hồi Chiến Tập 0', 'Truyện ngắn', 2021, 0, '117 x 176', 184, '/img/books/chut-thuat-hoi-chien-0.jpg', 'vi', 30000, 100, 100, 6, 1, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042212842', 'Chú Thuật Hồi Chiến Tập 2', 'Truyện ngắn', 2021, 0, '117 x 176', 184, '/img/books/chu-thuat-hoi-chien-2.jpg', 'vi', 30000, 100, 100, 6, 1, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042212847', 'Doraemon dài - Tập 14: Nobita và ba chàng hiệp sĩ mộng mơ', 'Truyện dài', 2021, 0, '130 x 190', 189, '/img/books/doraemon-vol-14.jpg', 'vi', 18000, 100, 100, 6, 1, '2022-04-29 09:10:55');

INSERT IGNORE INTO books (ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt) VALUES
('9786042268127', 'Chú Thuật Hồi Chiến Tập 1', 'Truyện ngắn', 2022, 0, '117 x 176', 184, '/img/books/chu-thuat-hoi-chien-tap-1.jpg', 'vi', 30000, 100, 100, 6, 1, '2022-04-29 09:10:55');

-- Composers (Tác giả - Sách)
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9784041046593', 4, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9784088802206', 12, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212811', 8, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212811', 9, 'Tác giả phụ');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212819', 8, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212819', 9, 'Tác giả phụ');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212831', 7, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212840', 10, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212842', 10, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042212847', 13, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042234252', 1, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042268127', 10, 'Tác giả chính');
INSERT IGNORE INTO composers (ISBN, AuthorID, Note) VALUES ('9786042268127', 11, 'Tác giả chính');

-- Users (Password plain-text: "123")
INSERT IGNORE INTO users (Username, Password, Fullname, Phone, Email, Avatar, Money, Status, CreatedAt, AccountTypeID) VALUES
('Admin', '123', 'Lý Quốc Hưng', '0123456789', 'admin@gmail.com', '/img/hacker.png', 0, 1, NOW(), 1);

INSERT IGNORE INTO users (Username, Password, Fullname, Phone, Email, Avatar, Money, Status, CreatedAt, AccountTypeID) VALUES
('QH', '123', 'Quốc Hưng', '0987654321', 'qh@gmail.com', '', 0, 0, NOW(), 2);

INSERT IGNORE INTO users (Username, Password, Fullname, Phone, Email, Avatar, Money, Status, CreatedAt, AccountTypeID) VALUES
('abc', '123', 'Nguyễn Văn A', '0123456788', 'user1@gmail.com', '', 0, 1, NOW(), 3);
