import React, { useEffect, useState } from 'react';
import { useSelector } from 'react-redux';
import { Link } from 'react-router-dom';
import './Dashboard.css';

const Dashboard = () => {
  const { user } = useSelector((state) => state.auth);
  const [stats, setStats] = useState({
    ordersInTransit: 0,
    activeSubscriptions: 0,
    savedPrescriptions: 0,
  });

  useEffect(() => {
    // Fetch dashboard stats
    // This would call your API
    setStats({
      ordersInTransit: 2,
      activeSubscriptions: 1,
      savedPrescriptions: 3,
    });
  }, []);

  return (
    <div className="dashboard-container">
      <div className="dashboard-header">
        <h1>Welcome back, {user?.firstName || 'User'}!</h1>
        <p>Manage your health essentials</p>
      </div>

      <div className="dashboard-grid">
        <div className="dashboard-card">
          <div className="card-icon orders-icon">📦</div>
          <h3>Orders in Transit</h3>
          <p className="card-number">{stats.ordersInTransit}</p>
          <Link to="/orders" className="card-link">Track Orders →</Link>
        </div>

        <div className="dashboard-card">
          <div className="card-icon subscriptions-icon">🔄</div>
          <h3>Active Subscriptions</h3>
          <p className="card-number">{stats.activeSubscriptions}</p>
          <Link to="/subscriptions" className="card-link">Manage Subscriptions →</Link>
        </div>

        <div className="dashboard-card">
          <div className="card-icon prescriptions-icon">📋</div>
          <h3>Saved Prescriptions</h3>
          <p className="card-number">{stats.savedPrescriptions}</p>
          <Link to="/prescriptions" className="card-link">View Prescriptions →</Link>
        </div>
      </div>

      <div className="quick-actions">
        <h2>Quick Actions</h2>
        <div className="action-buttons">
          <Link to="/shop/concerns" className="action-btn">
            <span className="icon">🩺</span>
            Shop by Health Concern
          </Link>
          <Link to="/shop/categories" className="action-btn">
            <span className="icon">🏥</span>
            Browse Categories
          </Link>
          <Link to="/upload-prescription" className="action-btn">
            <span className="icon">📤</span>
            Upload Prescription
          </Link>
        </div>
      </div>

      <div className="recent-orders">
        <h2>Recent Orders</h2>
        <div className="orders-list">
          <div className="order-item">
            <div className="order-details">
              <h4>Order #BW12345</h4>
              <p>2 items • ₹450.00</p>
              <span className="status in-transit">In Transit</span>
            </div>
            <button className="btn-secondary">Track Order</button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;