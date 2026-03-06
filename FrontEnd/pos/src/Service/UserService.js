import axios from "axios";

const BASE_URL = 'http://localhost:8081';

// ================= ADD USER =================
export const addUser = async (user) => {
  return await axios.post(`${BASE_URL}/admin/register`, user, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};

// ================= DELETE USER =================
export const deleteUser = async (id) => {
  return await axios.delete(`${BASE_URL}/admin/users/${id}`, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};

// ================= FETCH USERS =================
export const fetchUser = async () => {
  return await axios.get(`${BASE_URL}/admin/users`, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};
