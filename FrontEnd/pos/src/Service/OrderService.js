import axios from "axios";

export const latestOrder = async () => {
  const token = localStorage.getItem("token");

  return await axios.get("http://localhost:8081/orders/latest", {
    headers: {
      Authorization: `Bearer ${token}`
    }
  });

};

export const createOrder = async (order) => {
  const token = localStorage.getItem("token");

  return await axios.post("http://localhost:8081/orders",order, {
    headers: {
      Authorization: `Bearer ${token}`
    }
  });

};



export const deleteOrder = async (id) => {
  const token = localStorage.getItem("token");

  return await axios.delete(`http://localhost:8081/orders/${id}`, {
    headers: {
      Authorization: `Bearer ${token}`
    }
  });
};






