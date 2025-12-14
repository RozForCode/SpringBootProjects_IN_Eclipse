CREATE TABLE shoppingCart (
    id LONG AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) ,
    description TEXT,
    price DECIMAL(10,2) ,
    url TEXT,
    store VARCHAR(255),
	addDate DATE
);
