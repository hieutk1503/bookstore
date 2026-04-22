USE bht_bookstore;

-- Map slider images to files under static/img/sliders
UPDATE sliders SET Thumbnail = '/img/sliders/slider-1.png' WHERE SliderID = 1;
UPDATE sliders SET Thumbnail = '/img/sliders/slider-2.png' WHERE SliderID = 2;

-- Map book images to files under static/img/books
UPDATE books SET Thumbnail = '/img/books/conan-1.jpg' WHERE ISBN = '9786040000001';
UPDATE books SET Thumbnail = '/img/books/your-name.jpg' WHERE ISBN = '9786040000002';
UPDATE books SET Thumbnail = '/img/books/ky-nang-tu-hoc.jpg' WHERE ISBN = '9786040000003';
