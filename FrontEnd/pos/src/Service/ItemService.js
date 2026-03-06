import axios from "axios";

const BASE_URL = "http://localhost:8081";

// ================= ADD ITEM =================
export const addItem = async (item) => {
  return await axios.post(`${BASE_URL}/admin/items`, item, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};

// ================= DELETE ITEM =================
export const deleteItem = async (itemId) => {
  return await axios.delete(`${BASE_URL}/admin/items/${itemId}`, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};

// ================= FETCH ITEMS =================
export const fetchItems = async () => {
  return await axios.get(`${BASE_URL}/items`, {  // note: /items, not /admin/items
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};
