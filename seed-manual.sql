USE bht_bookstore;

-- 1) Roles
INSERT INTO account_types (AccountTypeID, AccountTypeName) VALUES
(1, 'Quan tri vien'),
(2, 'Nhan vien'),
(3, 'Thanh vien')
ON DUPLICATE KEY UPDATE AccountTypeName = VALUES(AccountTypeName);

-- 2) Categories
INSERT INTO categories (CategoryID, CategoryName) VALUES
(1, 'Truyen tranh'),
(2, 'Van hoc'),
(3, 'Ky nang')
ON DUPLICATE KEY UPDATE CategoryName = VALUES(CategoryName);

-- 3) Languages
INSERT INTO languages (LanguageID, LanguageName) VALUES
('vi', 'Tieng Viet'),
('en', 'English')
ON DUPLICATE KEY UPDATE LanguageName = VALUES(LanguageName);

-- 4) Publishers
INSERT INTO publishes (PublishID, PublishName, Phone, Address, Fax) VALUES
(1, 'NXB Kim Dong', '02839390465', 'TP Ho Chi Minh', ''),
(2, 'NXB Tre', '02839330000', 'TP Ho Chi Minh', '')
ON DUPLICATE KEY UPDATE
  PublishName = VALUES(PublishName),
  Phone = VALUES(Phone),
  Address = VALUES(Address),
  Fax = VALUES(Fax);

-- 5) Sliders
-- Note image: repo currently only has /img/log.svg and /img/register.svg
INSERT INTO sliders (SliderID, SliderName, Description, Thumbnail, Status) VALUES
(1, 'Chao mung den BHT', 'Sach moi moi ngay', '/img/log.svg', 1),
(2, 'Uu dai thanh vien', 'Giam gia theo tung dot', '/img/register.svg', 1)
ON DUPLICATE KEY UPDATE
  SliderName = VALUES(SliderName),
  Description = VALUES(Description),
  Thumbnail = VALUES(Thumbnail),
  Status = VALUES(Status);

-- 6) Books
-- Thumbnail points to existing SVG to avoid broken paths.
INSERT INTO books
(ISBN, BookTitle, Description, PublishYear, Weight, Size, PageNumber, Thumbnail, LanguageID, Price, QuantitySold, InventoryNumber, CategoryID, PublishID, UpdatedAt)
VALUES
('9786040000001', 'Conan Tap 1', 'Truyen tranh trinh tham', 2022, 180, '117x176', 184, '/img/log.svg', 'vi', 25000, 50, 120, 1, 1, NOW()),
('9786040000002', 'Your Name', 'Tieu thuyet chuyen the', 2021, 200, '130x190', 220, '/img/register.svg', 'vi', 65000, 30, 80, 2, 2, NOW()),
('9786040000003', 'Ky Nang Tu Hoc', 'Sach ky nang phat trien ban than', 2023, 250, '145x205', 260, '/img/log.svg', 'vi', 89000, 15, 60, 3, 2, NOW())
ON DUPLICATE KEY UPDATE
  BookTitle = VALUES(BookTitle),
  Description = VALUES(Description),
  PublishYear = VALUES(PublishYear),
  Weight = VALUES(Weight),
  Size = VALUES(Size),
  PageNumber = VALUES(PageNumber),
  Thumbnail = VALUES(Thumbnail),
  LanguageID = VALUES(LanguageID),
  Price = VALUES(Price),
  QuantitySold = VALUES(QuantitySold),
  InventoryNumber = VALUES(InventoryNumber),
  CategoryID = VALUES(CategoryID),
  PublishID = VALUES(PublishID),
  UpdatedAt = VALUES(UpdatedAt);

-- 7) Demo users (password is BCrypt for 123456)
INSERT INTO users
(Username, Password, Fullname, Phone, Email, Avatar, Money, Status, CreatedAt, AccountTypeID)
VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Admin BHT', '0900000001', 'admin@bht.local', '/img/log.svg', 0, 1, NOW(), 1),
('member1', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Thanh vien 1', '0900000002', 'member1@bht.local', '/img/register.svg', 0, 1, NOW(), 3)
ON DUPLICATE KEY UPDATE
  Password = VALUES(Password),
  Fullname = VALUES(Fullname),
  Phone = VALUES(Phone),
  Email = VALUES(Email),
  Avatar = VALUES(Avatar),
  Money = VALUES(Money),
  Status = VALUES(Status),
  AccountTypeID = VALUES(AccountTypeID);
