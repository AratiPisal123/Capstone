import React from 'react';
import { Link } from 'react-router-dom';
import './Footer.css';

const Footer = () => {
  return (
    <footer className="footer">
      <div className="footer-container">
        <div className="footer-section">
          <h3>BlueWall</h3>
          <p>Your trusted healthcare partner</p>
        </div>

        <div className="footer-section">
          <h4>Quick Links</h4>
          <Link to="/about">About Us</Link>
          <Link to="/contact">Contact</Link>
          <Link to="/faq">FAQ</Link>
        </div>

        <div className="footer-section">
          <h4>Legal</h4>
          <Link to="/terms">Terms & Conditions</Link>
          <Link to="/privacy">Privacy Policy</Link>
          <Link to="/shipping">Shipping Policy</Link>
        </div>

        <div className="footer-section">
          <h4>Contact</h4>
          <p>Email: support@bluewall.com</p>
          <p>Phone: +91 12345 67890</p>
        </div>
      </div>

      <div className="footer-bottom">
        <p>&copy; 2025 BlueWall. All rights reserved.</p>
      </div>
    </footer>
  );
};

export default Footer;