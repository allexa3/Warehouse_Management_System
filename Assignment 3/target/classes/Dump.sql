-- Create the database
CREATE DATABASE IF NOT EXISTS clientsdb;
USE clientsdb;

-- Create Clients table
CREATE TABLE IF NOT EXISTS clients (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(200) NOT NULL,
    email VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    PRIMARY KEY (id)
    );

-- Create Products table
CREATE TABLE IF NOT EXISTS products (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(200),
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    PRIMARY KEY (id)
    );

-- Create Orders table
CREATE TABLE IF NOT EXISTS orders (
    id INT NOT NULL AUTO_INCREMENT,
    client_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    FOREIGN KEY (client_id) REFERENCES clients(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
    );

ALTER TABLE clientsdb.clients
    ADD CONSTRAINT unique_email UNIQUE (email);

ALTER TABLE clientsdb.products
    ADD CONSTRAINT unique_name UNIQUE (name);
