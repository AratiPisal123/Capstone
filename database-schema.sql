-- =====================================================
-- BlueWall Drug Management System - Master Database Schema
-- Customer Persona Tables
-- =====================================================

-- Drop existing database if exists
DROP DATABASE IF EXISTS bluewall_master;
CREATE DATABASE bluewall_master CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bluewall_master;

-- =====================================================
-- 1. IDENTITY & ACCOUNT TABLES
-- =====================================================

-- Users Table (Core Authentication)
CREATE TABLE users (
    user_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20) UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    email_verified BOOLEAN DEFAULT FALSE,
    phone_verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    last_login_at TIMESTAMP NULL,
    INDEX idx_email (email),
    INDEX idx_phone (phone),
    INDEX idx_active (is_active)
) ENGINE=InnoDB;

-- User Profiles (Extended PII)
CREATE TABLE user_profiles (
    user_id VARCHAR(36) PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    dob DATE,
    gender ENUM('male', 'female', 'other', 'prefer_not') DEFAULT 'prefer_not',
    preferred_language VARCHAR(10) DEFAULT 'en-IN',
    marketing_opt_in BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- User Addresses
CREATE TABLE user_addresses (
    address_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36) NOT NULL,
    type ENUM('shipping', 'billing', 'both') DEFAULT 'shipping',
    line1 VARCHAR(255) NOT NULL,
    line2 VARCHAR(255),
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20) NOT NULL,
    country VARCHAR(50) DEFAULT 'India',
    is_default BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_default (is_default)
) ENGINE=InnoDB;

-- Auth Sessions (JWT metadata)
CREATE TABLE auth_sessions (
    session_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36) NOT NULL,
    ip_address VARCHAR(45),
    user_agent TEXT,
    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP NOT NULL,
    revoked_at TIMESTAMP NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_expires (expires_at)
) ENGINE=InnoDB;

-- =====================================================
-- 2. CATALOG & INVENTORY TABLES
-- =====================================================

-- Categories
CREATE TABLE categories (
    category_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    parent_id VARCHAR(36),
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) UNIQUE NOT NULL,
    description TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (parent_id) REFERENCES categories(category_id) ON DELETE SET NULL,
    INDEX idx_slug (slug),
    INDEX idx_parent (parent_id)
) ENGINE=InnoDB;

-- Brands
CREATE TABLE brands (
    brand_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    name VARCHAR(255) NOT NULL UNIQUE,
    manufacturer_name VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Products
CREATE TABLE products (
    product_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    sku VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(500) NOT NULL,
    description TEXT,
    category_id VARCHAR(36),
    brand_id VARCHAR(36),
    prescription_required BOOLEAN DEFAULT FALSE,
    dosage_form ENUM('tablet', 'syrup', 'capsule', 'injection', 'cream', 'gel') DEFAULT 'tablet',
    strength VARCHAR(50),
    pack_size VARCHAR(50),
    gtin VARCHAR(50),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id) ON DELETE SET NULL,
    FOREIGN KEY (brand_id) REFERENCES brands(brand_id) ON DELETE SET NULL,
    INDEX idx_sku (sku),
    INDEX idx_category (category_id),
    INDEX idx_brand (brand_id),
    INDEX idx_rx (prescription_required),
    FULLTEXT idx_search (name, description)
) ENGINE=InnoDB;

-- Product Prices
CREATE TABLE product_prices (
    price_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    product_id VARCHAR(36) NOT NULL,
    currency VARCHAR(3) DEFAULT 'INR',
    mrp DECIMAL(10,2) NOT NULL,
    sale_price DECIMAL(10,2),
    valid_from TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    valid_to TIMESTAMP NULL,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    INDEX idx_product (product_id),
    INDEX idx_validity (valid_from, valid_to)
) ENGINE=InnoDB;

-- Warehouses
CREATE TABLE warehouses (
    warehouse_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    name VARCHAR(255) NOT NULL,
    city VARCHAR(100),
    state VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Product Inventory
CREATE TABLE product_inventory (
    inventory_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    product_id VARCHAR(36) NOT NULL,
    warehouse_id VARCHAR(36) NOT NULL,
    quantity_available INT DEFAULT 0,
    reorder_level INT DEFAULT 10,
    lot_number VARCHAR(50),
    expiry_date DATE,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    FOREIGN KEY (warehouse_id) REFERENCES warehouses(warehouse_id) ON DELETE CASCADE,
    UNIQUE KEY uk_product_warehouse (product_id, warehouse_id),
    INDEX idx_quantity (quantity_available)
) ENGINE=InnoDB;

-- Product Images
CREATE TABLE product_images (
    image_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    product_id VARCHAR(36) NOT NULL,
    url VARCHAR(500) NOT NULL,
    alt_text VARCHAR(255),
    sort_order INT DEFAULT 0,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    INDEX idx_product (product_id)
) ENGINE=InnoDB;

-- =====================================================
-- 3. CART & CHECKOUT TABLES
-- =====================================================

-- Carts
CREATE TABLE carts (
    cart_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36),
    session_id VARCHAR(255),
    status ENUM('active', 'converted', 'abandoned') DEFAULT 'active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_session (session_id),
    INDEX idx_status (status)
) ENGINE=InnoDB;

-- Cart Items
CREATE TABLE cart_items (
    cart_item_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    cart_id VARCHAR(36) NOT NULL,
    product_id VARCHAR(36) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    unit_price_snapshot DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (cart_id) REFERENCES carts(cart_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    INDEX idx_cart (cart_id),
    INDEX idx_product (product_id)
) ENGINE=InnoDB;

-- Prescriptions
CREATE TABLE prescriptions (
    prescription_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36) NOT NULL,
    doctor_name VARCHAR(255),
    doctor_registration_no VARCHAR(100),
    prescription_date DATE,
    file_url VARCHAR(500),
    status ENUM('uploaded', 'under_review', 'approved', 'rejected', 'expired') DEFAULT 'uploaded',
    reviewed_by VARCHAR(36),
    review_notes TEXT,
    valid_until DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status)
) ENGINE=InnoDB;

-- Prescription Products
CREATE TABLE prescription_products (
    id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    prescription_id VARCHAR(36) NOT NULL,
    product_id VARCHAR(36) NOT NULL,
    max_quantity INT,
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(prescription_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    INDEX idx_prescription (prescription_id)
) ENGINE=InnoDB;

-- =====================================================
-- 4. ORDERS & FULFILLMENT TABLES
-- =====================================================

-- Orders
CREATE TABLE orders (
    order_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36) NOT NULL,
    order_number VARCHAR(50) NOT NULL UNIQUE,
    status ENUM('pending', 'confirmed', 'packed', 'shipped', 'delivered', 'cancelled', 'returned') DEFAULT 'pending',
    subtotal_amount DECIMAL(10,2) NOT NULL,
    discount_amount DECIMAL(10,2) DEFAULT 0.00,
    tax_amount DECIMAL(10,2) DEFAULT 0.00,
    shipping_amount DECIMAL(10,2) DEFAULT 0.00,
    total_amount DECIMAL(10,2) NOT NULL,
    currency VARCHAR(3) DEFAULT 'INR',
    billing_address_id VARCHAR(36),
    shipping_address_id VARCHAR(36),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (billing_address_id) REFERENCES user_addresses(address_id) ON DELETE SET NULL,
    FOREIGN KEY (shipping_address_id) REFERENCES user_addresses(address_id) ON DELETE SET NULL,
    INDEX idx_user_id (user_id),
    INDEX idx_order_number (order_number),
    INDEX idx_status (status),
    INDEX idx_created (created_at)
) ENGINE=InnoDB;

-- Order Items
CREATE TABLE order_items (
    order_item_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    order_id VARCHAR(36) NOT NULL,
    product_id VARCHAR(36) NOT NULL,
    product_name_snapshot VARCHAR(500),
    unit_price DECIMAL(10,2) NOT NULL,
    quantity INT NOT NULL,
    tax_rate DECIMAL(5,2) DEFAULT 0.00,
    total_line_amount DECIMAL(10,2) NOT NULL,
    prescription_id VARCHAR(36),
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(prescription_id) ON DELETE SET NULL,
    INDEX idx_order (order_id)
) ENGINE=InnoDB;

-- Shipments
CREATE TABLE shipments (
    shipment_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    order_id VARCHAR(36) NOT NULL,
    warehouse_id VARCHAR(36),
    carrier_name VARCHAR(255),
    tracking_number VARCHAR(100),
    status ENUM('pending', 'shipped', 'delivered') DEFAULT 'pending',
    shipped_at TIMESTAMP NULL,
    delivered_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (warehouse_id) REFERENCES warehouses(warehouse_id) ON DELETE SET NULL,
    INDEX idx_order (order_id),
    INDEX idx_tracking (tracking_number)
) ENGINE=InnoDB;

-- =====================================================
-- 5. PAYMENTS TABLES
-- =====================================================

-- Payments
CREATE TABLE payments (
    payment_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    order_id VARCHAR(36) NOT NULL,
    provider ENUM('Razorpay', 'PayU', 'UPI', 'Card', 'Wallet', 'COD') DEFAULT 'Card',
    provider_txn_id VARCHAR(255) UNIQUE,
    status ENUM('initiated', 'authorized', 'captured', 'failed', 'refunded') DEFAULT 'initiated',
    amount DECIMAL(10,2) NOT NULL,
    currency VARCHAR(3) DEFAULT 'INR',
    payment_method_details JSON,
    captured_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    INDEX idx_order (order_id),
    INDEX idx_status (status)
) ENGINE=InnoDB;

-- =====================================================
-- 6. PROMOTIONS TABLES
-- =====================================================

-- Promotions
CREATE TABLE promotions (
    promo_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    code VARCHAR(50) NOT NULL UNIQUE,
    type ENUM('percent', 'fixed', 'free_shipping', 'bogo') DEFAULT 'percent',
    value DECIMAL(10,2) NOT NULL,
    max_uses INT,
    per_user_limit INT DEFAULT 1,
    starts_at TIMESTAMP NOT NULL,
    ends_at TIMESTAMP NOT NULL,
    conditions JSON,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_code (code),
    INDEX idx_active (is_active)
) ENGINE=InnoDB;

-- =====================================================
-- 7. CUSTOMER EXPERIENCE TABLES
-- =====================================================

-- Wishlists
CREATE TABLE wishlists (
    wishlist_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36) NOT NULL,
    name VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB;

-- Wishlist Items
CREATE TABLE wishlist_items (
    wishlist_item_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    wishlist_id VARCHAR(36) NOT NULL,
    product_id VARCHAR(36) NOT NULL,
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (wishlist_id) REFERENCES wishlists(wishlist_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    UNIQUE KEY uk_wishlist_product (wishlist_id, product_id)
) ENGINE=InnoDB;

-- Support Tickets
CREATE TABLE support_tickets (
    ticket_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36) NOT NULL,
    subject VARCHAR(500) NOT NULL,
    description TEXT,
    category ENUM('order', 'payment', 'delivery', 'product', 'prescription') DEFAULT 'order',
    status ENUM('open', 'pending_user', 'pending_internal', 'resolved', 'closed') DEFAULT 'open',
    priority ENUM('low', 'medium', 'high') DEFAULT 'medium',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status)
) ENGINE=InnoDB;

-- Notifications
CREATE TABLE notifications (
    notification_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    user_id VARCHAR(36) NOT NULL,
    channel ENUM('email', 'sms', 'push', 'whatsapp') DEFAULT 'email',
    template_key VARCHAR(100),
    payload JSON,
    status ENUM('queued', 'sent', 'failed') DEFAULT 'queued',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sent_at TIMESTAMP NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status)
) ENGINE=InnoDB;

-- =====================================================
-- 8. AUDIT & COMPLIANCE TABLES
-- =====================================================

-- Audit Logs
CREATE TABLE audit_logs (
    audit_id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    actor_user_id VARCHAR(36),
    action VARCHAR(100) NOT NULL,
    entity_type ENUM('user', 'order', 'prescription', 'product') NOT NULL,
    entity_id VARCHAR(36) NOT NULL,
    details JSON,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (actor_user_id) REFERENCES users(user_id) ON DELETE SET NULL,
    INDEX idx_entity (entity_type, entity_id),
    INDEX idx_created (created_at)
) ENGINE=InnoDB;

-- =====================================================
-- SAMPLE DATA INSERTION (5 records each)
-- =====================================================

-- Insert Users
INSERT INTO users (user_id, email, phone, password_hash, is_active, email_verified, phone_verified) VALUES
('u1', 'john.doe@example.com', '+919876543210', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhku', TRUE, TRUE, TRUE),
('u2', 'jane.smith@example.com', '+919876543211', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhku', TRUE, TRUE, FALSE),
('u3', 'bob.wilson@example.com', '+919876543212', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhku', TRUE, FALSE, TRUE),
('u4', 'alice.brown@example.com', '+919876543213', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhku', TRUE, TRUE, TRUE),
('u5', 'charlie.davis@example.com', '+919876543214', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhku', FALSE, FALSE, FALSE);

-- Insert User Profiles
INSERT INTO user_profiles (user_id, first_name, last_name, dob, gender, marketing_opt_in) VALUES
('u1', 'John', 'Doe', '1990-05-15', 'male', TRUE),
('u2', 'Jane', 'Smith', '1985-08-22', 'female', TRUE),
('u3', 'Bob', 'Wilson', '1992-03-10', 'male', FALSE),
('u4', 'Alice', 'Brown', '1988-11-30', 'female', TRUE),
('u5', 'Charlie', 'Davis', '1995-07-18', 'other', FALSE);

-- Insert User Addresses
INSERT INTO user_addresses (address_id, user_id, type, line1, line2, city, state, postal_code, is_default) VALUES
('a1', 'u1', 'both', '123 MG Road', 'Near City Center', 'Mumbai', 'Maharashtra', '400001', TRUE),
('a2', 'u1', 'shipping', '456 Park Street', 'Apt 5B', 'Mumbai', 'Maharashtra', '400002', FALSE),
('a3', 'u2', 'shipping', '789 Brigade Road', NULL, 'Bangalore', 'Karnataka', '560001', TRUE),
('a4', 'u3', 'both', '321 Anna Salai', 'Floor 3', 'Chennai', 'Tamil Nadu', '600002', TRUE),
('a5', 'u4', 'shipping', '654 Rajpath', NULL, 'Delhi', 'Delhi', '110001', TRUE);

-- Insert Categories
INSERT INTO categories (category_id, parent_id, name, slug, description, is_active) VALUES
('c1', NULL, 'Medicines', 'medicines', 'Prescription and OTC medicines', TRUE),
('c2', 'c1', 'Pain Relief', 'pain-relief', 'Pain management medications', TRUE),
('c3', 'c1', 'Cold & Cough', 'cold-cough', 'Cold and flu medications', TRUE),
('c4', NULL, 'Personal Care', 'personal-care', 'Personal hygiene products', TRUE),
('c5', NULL, 'Wellness', 'wellness', 'Health supplements and vitamins', TRUE);

-- Insert Brands
INSERT INTO brands (brand_id, name, manufacturer_name, is_active) VALUES
('b1', 'Cipla', 'Cipla Ltd', TRUE),
('b2', 'Sun Pharma', 'Sun Pharmaceutical Industries Ltd', TRUE),
('b3', 'Dr. Reddys', 'Dr. Reddys Laboratories Ltd', TRUE),
('b4', 'Himalaya', 'Himalaya Drug Company', TRUE),
('b5', 'Dabur', 'Dabur India Ltd', TRUE);

-- Insert Products
INSERT INTO products (product_id, sku, name, description, category_id, brand_id, prescription_required, dosage_form, strength, pack_size, is_active) VALUES
('p1', 'CIP001', 'Paracetamol 500mg', 'Pain and fever relief tablets', 'c2', 'b1', FALSE, 'tablet', '500mg', '10 tablets', TRUE),
('p2', 'SUN002', 'Cough Syrup', 'Relief from dry cough', 'c3', 'b2', FALSE, 'syrup', '100ml', '1 bottle', TRUE),
('p3', 'DRR003', 'Antibiotic Capsules', 'Bacterial infection treatment', 'c1', 'b3', TRUE, 'capsule', '250mg', '10 capsules', TRUE),
('p4', 'HIM004', 'Vitamin C Tablets', 'Immunity booster', 'c5', 'b4', FALSE, 'tablet', '500mg', '30 tablets', TRUE),
('p5', 'DAB005', 'Pain Relief Gel', 'Topical pain relief', 'c2', 'b5', FALSE, 'gel', '30g', '1 tube', TRUE);

-- Insert Product Prices
INSERT INTO product_prices (price_id, product_id, mrp, sale_price) VALUES
('pp1', 'p1', 50.00, 45.00),
('pp2', 'p2', 120.00, 108.00),
('pp3', 'p3', 250.00, 225.00),
('pp4', 'p4', 300.00, 270.00),
('pp5', 'p5', 180.00, 162.00);

-- Insert Warehouses
INSERT INTO warehouses (warehouse_id, name, city, state, is_active) VALUES
('w1', 'Mumbai Central Warehouse', 'Mumbai', 'Maharashtra', TRUE),
('w2', 'Bangalore Hub', 'Bangalore', 'Karnataka', TRUE),
('w3', 'Delhi Distribution Center', 'Delhi', 'Delhi', TRUE),
('w4', 'Chennai Facility', 'Chennai', 'Tamil Nadu', TRUE),
('w5', 'Pune Storage', 'Pune', 'Maharashtra', TRUE);

-- Insert Product Inventory
INSERT INTO product_inventory (inventory_id, product_id, warehouse_id, quantity_available, reorder_level) VALUES
('i1', 'p1', 'w1', 500, 50),
('i2', 'p2', 'w1', 200, 30),
('i3', 'p3', 'w2', 150, 25),
('i4', 'p4', 'w3', 300, 40),
('i5', 'p5', 'w1', 100, 20);

-- Insert Product Images
INSERT INTO product_images (image_id, product_id, url, alt_text, sort_order) VALUES
('img1', 'p1', '/images/paracetamol.jpg', 'Paracetamol 500mg tablets', 1),
('img2', 'p2', '/images/cough-syrup.jpg', 'Cough syrup bottle', 1),
('img3', 'p3', '/images/antibiotic.jpg', 'Antibiotic capsules', 1),
('img4', 'p4', '/images/vitamin-c.jpg', 'Vitamin C tablets', 1),
('img5', 'p5', '/images/pain-gel.jpg', 'Pain relief gel tube', 1);

-- Insert Promotions
INSERT INTO promotions (promo_id, code, type, value, max_uses, starts_at, ends_at, is_active) VALUES
('pr1', 'WELCOME10', 'percent', 10.00, 1000, NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), TRUE),
('pr2', 'FIRSTORDER', 'fixed', 50.00, 500, NOW(), DATE_ADD(NOW(), INTERVAL 60 DAY), TRUE),
('pr3', 'FREESHIP', 'free_shipping', 0.00, 2000, NOW(), DATE_ADD(NOW(), INTERVAL 15 DAY), TRUE),
('pr4', 'HEALTH20', 'percent', 20.00, 100, NOW(), DATE_ADD(NOW(), INTERVAL 7 DAY), TRUE),
('pr5', 'SAVE100', 'fixed', 100.00, 50, NOW(), DATE_ADD(NOW(), INTERVAL 3 DAY), TRUE);

-- Insert Wishlists
INSERT INTO wishlists (wishlist_id, user_id, name) VALUES
('wl1', 'u1', 'My Favorites'),
('wl2', 'u2', 'Health Essentials'),
('wl3', 'u3', 'Monthly Needs'),
('wl4', 'u4', 'Family Care'),
('wl5', 'u1', 'Wishlist 2');

-- Insert Wishlist Items
INSERT INTO wishlist_items (wishlist_item_id, wishlist_id, product_id) VALUES
('wli1', 'wl1', 'p1'),
('wli2', 'wl1', 'p4'),
('wli3', 'wl2', 'p2'),
('wli4', 'wl3', 'p5'),
('wli5', 'wl4', 'p3');

-- =====================================================
-- INDEXES FOR PERFORMANCE OPTIMIZATION
-- =====================================================

-- Additional composite indexes
CREATE INDEX idx_user_active_login ON users(is_active, last_login_at);
CREATE INDEX idx_order_user_created ON orders(user_id, created_at DESC);
CREATE INDEX idx_product_category_active ON products(category_id, is_active);
CREATE INDEX idx_inventory_product_qty ON product_inventory(product_id, quantity_available);

-- =====================================================
-- DATABASE SETUP COMPLETE
-- =====================================================