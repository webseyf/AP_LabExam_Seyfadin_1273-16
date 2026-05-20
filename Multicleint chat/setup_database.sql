-- Run this in phpMyAdmin or MySQL console
CREATE DATABASE IF NOT EXISTS chatapp;
USE chatapp;

CREATE TABLE IF NOT EXISTS messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user VARCHAR(255),
    msg TEXT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
