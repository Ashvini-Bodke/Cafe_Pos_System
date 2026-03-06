import { useEffect, useState } from "react";
import "./Home.css";
import { fetchDashBoardData } from "./../../Service/Dashboard";
import toast from "react-hot-toast";

export default function Home() {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const loadData = async () => {
      try {
        const response = await fetchDashBoardData();
        setData(response.data);
      } catch (error) {
        console.error(error);
        toast.error("Unable to display the data"); // ✔️ better toast
      } finally {
        setLoading(false);
      }
    };

    loadData();
  }, []);

  if (loading) {
    return <div className="loading">Loading dashboard...</div>;
  }

  if (!data) {
    return (
      <div className="error">
        failed to load the dashboard data..
      </div>
    );
  }

  return (
    <div className="dashboard-wrapper">
      <div className="dashboard-container">

        {/* SAME className: starts-grid */}
        <div className="starts-grid">

          <div className="start-card">
            <div className="start-icon">
              <i className="bi bi-currency-rupee"></i>
            </div>
            <div className="start-content">
              <h3>Today's Sales</h3>

              <p>&#8377;{(data.todaysSales ?? 0).toFixed(2)}</p>
            </div>
          </div>

          <div className="start-card">
            <div className="start-icon">
              <i className="bi bi-cart-check"></i>
            </div>
            <div className="start-content">
              <h3>Today's Orders</h3>

             
              <p>{data.todayOrderCount ?? 0}</p>
            </div>
          </div>

        </div>

        <div className="recent-orders-card">
          <h4 className="recent-orders-title">
            <i className="bi bi-clock-history"></i>
            {" "}Recent Orders
          </h4>

          <div className="orders-table-container">
            <table className="orders-table">

              <thead>
                <tr>
                  <th>Order Id</th>
                  <th>Customer</th>
                  <th>Amount</th>
                  <th>Payment</th>
                  <th>Status</th>
                  <th>Time</th>
                </tr>
              </thead>

              <tbody>
                {(data.recentOrders ?? []).map((order) => (

                  <tr key={order.orderId}>

                    <td>
                      {order.orderId?.substring(0, 8)}...
                    </td>

                    <td>{order.customerName}</td>

                    <td>
                      &#8377;{(order.grandTotal ?? 0).toFixed(2)}
                    </td>

                    <td>
                      <span
                        className={`payment-method ${order.paymentMethod?.toLowerCase()}`}
                      >
                        {order.paymentMethod}
                      </span>
                    </td>

                    <td>
                      <span
                        className={`status-badge ${order.paymentDetails?.status?.toLowerCase()}`}
                      >
                        {order.paymentDetails?.status}
                      </span>
                    </td>

                    <td>
                      {order.createdAt
                        ? new Date(order.createdAt).toLocaleTimeString([], {
                            hour: "2-digit",
                            minute: "2-digit",
                          })
                        : "--"}
                    </td>

                  </tr>

                ))}
              </tbody>

            </table>
          </div>
        </div>

      </div>
    </div>
  );
}
