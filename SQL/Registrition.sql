
-- CREATE TABLE users (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     first_name VARCHAR(50) NOT NULL,
--     last_name VARCHAR(50) NOT NULL,
--     email VARCHAR(100) UNIQUE NOT NULL,
--     password VARCHAR(255) NOT NULL,
--     phone VARCHAR(15) UNIQUE NOT NULL,
--     email_verified TINYINT(1) DEFAULT 0,
--     phone_verified TINYINT(1) DEFAULT 0,
--     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
-- );

-- CREATE TABLE otp_verification (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     email VARCHAR(100),
--     phone VARCHAR(15),
--     otp VARCHAR(6) NOT NULL,
--     type ENUM('email', 'phone') NOT NULL,
--     expiration_time DATETIME NOT NULL
-- );

-- CREATE TABLE email_otps (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     email VARCHAR(100) NOT NULL,
--     otp VARCHAR(10) NOT NULL,
--     expires_at DATETIME NOT NULL,
--     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
-- );

-- CREATE TABLE phone_otps (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     phone VARCHAR(15) NOT NULL,
--     otp VARCHAR(10) NOT NULL,
--     expires_at DATETIME NOT NULL,
--     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
-- );

commit;

