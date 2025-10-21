-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS blood_bank;
USE blood_bank;

-- Create donor table
CREATE TABLE IF NOT EXISTS donor (
    donor_id int PRIMARY KEY AUTO_INCREMENT,
    donor_first_name varchar(20) NOT NULL,
    donor_last_name varchar(20) NOT NULL,
    donor_blood_type varchar(4) NOT NULL,
    donor_number varchar(20) NOT NULL,
    donor_email varchar(50) NOT NULL,
    donor_address varchar(100) NOT NULL,
    donor_age int NOT NULL,
    pass varchar(30) NOT NULL,
    donor_gender varchar(7) NOT NULL
);

-- Create blood_type table
CREATE TABLE IF NOT EXISTS blood_type (
    blood_type varchar(5) PRIMARY KEY NOT NULL,
    available_number int
);

-- Create recieptence table
CREATE TABLE IF NOT EXISTS recieptence (
    recieptence_first_name varchar(50) NOT NULL,
    recieptence_last_name varchar(50) NOT NULL,
    recieptence_number varchar(20) NOT NULL,
    blood_type2 varchar(5) NOT NULL,
    blood_bags int NOT NULL,
    FOREIGN KEY (blood_type2) REFERENCES blood_type(blood_type)
);

-- Create staff table
CREATE TABLE IF NOT EXISTS staff (
    id varchar(30) PRIMARY KEY,
    password varchar(30)
);

-- Create log table
CREATE TABLE IF NOT EXISTS log (
    id varchar(15) PRIMARY KEY,
    pas varchar(15),
    ct int
);

-- Insert initial blood types
INSERT INTO blood_type (blood_type, available_number) VALUES 
('A+', 15),
('A-', 20),
('B+', 35),
('B-', 45),
('AB+', 75),
('AB-', 10),
('O+', 50),
('O-', 25);

-- Insert default staff members
INSERT INTO staff (id, password) VALUES 
('1', 'romany'),
('2', 'sameh');

-- Insert default log entry
INSERT INTO log (id, pas, ct) VALUES ('o', 'r', 1);