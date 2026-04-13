CREATE TABLE products (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    price DOUBLE
);

CREATE TABLE orders (
    id INT PRIMARY KEY,
    product_id INT,
    quantity INT
);