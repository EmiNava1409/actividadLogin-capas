
CREATE DATABASE loginmvc;

USE loginmvc;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100),
    correo VARCHAR(100),
    password VARCHAR(255)
);
