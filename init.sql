-- Library Management System Database Initialization Script

-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS library;

-- Use the database
USE library;

-- Create the books table
CREATE TABLE IF NOT EXISTS books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    available BOOLEAN DEFAULT TRUE
);
