import React, { useEffect, useState } from 'react';
import './OrdersPage.css';
import orderApi from '../api/orderApi.js'

const OrdersPage = () => {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filter, setFilter] = useState('ALL');

  useEffect(() => {
    loadOrders();
  }, []);

  const loadOrders = async () => {
    try {
      const response = await orderApi.getOrders();
      setOrders(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Error loading orders:', error);
      setLoading(false);
    }
  };

  const filteredOrders = orders.filter(order => {
    if (filter === 'ALL') return true;
    return order.status === filter;
  });

  if (loading) return <div className="loader">Loading orders...</div>;

  return (
    <div className="orders-container">
      <h1>My Orders</h1>

      <div className="orders-filters">
        <button 
          className={filter === 'ALL' ? 'active' : ''} 
          onClick={() => setFilter('ALL')}
        >
          All Orders
        </button>
        <button 
          className={filter === 'PENDING' ? 'active' : ''} 
          onClick={() => setFilter('PENDING')}
        >
          In Transit
        </button>
        <button 
          className={filter === 'DELIVERED' ? 'active' : ''} 
          onClick={() => setFilter('DELIVERED')}
        >
          Delivered
        </button>
        <button 
          className={filter === 'CANCELLED' ? 'active' : ''} 
          onClick={() => setFilter('CANCELLED')}
        >
          Cancelled
        </button>
      </div>

      <div className="orders-list">
        {filteredOrders.length === 0 ? (
          <div className="empty-state">
            <p>No orders found</p>
          </div>
        ) : (
          filteredOrders.map((order) => (
            <div key={order.orderId} className="order-card">
              <div className="order-header">
                <div>
                  <h3>Order #{order.orderNumber}</h3>
                  <p className="order-date">
                    Placed on {new Date(order.createdAt).toLocaleDateString()}
                  </p>
                </div>
                <span className={`order-status status-${order.status.toLowerCase()}`}>
                  {order.status}
                </span>
              </div>

              <div className="order-details">
                <div className="order-items">
                  <p>{order.itemCount} items</p>
                  <p className="order-total">₹{order.totalAmount}</p>
                </div>
                <div className="order-actions">
                  <button className="btn-secondary">Track Order</button>
                  <button className="btn-secondary">View Details</button>
                </div>
              </div>
            </div>
          ))
        )}
      </div>
    </div>
  );
};

export default OrdersPage;