CREATE DATABASE contact;
use contact;
CREATE TABLE details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    message TEXT
);

SELECT*FROM details;