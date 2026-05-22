CREATE DATABASE order_management;

USE order_management;

CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(255),
    role VARCHAR(20)
);

CREATE TABLE products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DOUBLE,
    quantity INT,
    status VARCHAR(20)
);

CREATE TABLE cart (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT UNIQUE,

    CONSTRAINT fk_cart_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
);

CREATE TABLE cart_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    cart_id BIGINT,
    product_id BIGINT,
    quantity INT,

    CONSTRAINT fk_cartitem_cart
    FOREIGN KEY (cart_id)
    REFERENCES cart(id),

    CONSTRAINT fk_cartitem_product
    FOREIGN KEY (product_id)
    REFERENCES products(id)
);

CREATE TABLE orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_date DATETIME,
    total_amount DOUBLE,
    user_id BIGINT,

    CONSTRAINT fk_order_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
);

CREATE TABLE order_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    orders_id BIGINT,
    product_id BIGINT,
    quantity INT,
    price DOUBLE,

    CONSTRAINT fk_orderitem_order
    FOREIGN KEY (orders_id)
    REFERENCES orders(id),

    CONSTRAINT fk_orderitem_product
    FOREIGN KEY (product_id)
    REFERENCES products(id)
);