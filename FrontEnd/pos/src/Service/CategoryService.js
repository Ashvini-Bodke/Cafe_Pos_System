import axios from "axios";

const BASE_URL = 'http://localhost:8081';

export const addCategory = async (category) => {
  return await axios.post(`${BASE_URL}/admin/categories`, category, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};

export const deleteCategory = async (categoryId) => {
  return await axios.delete(`${BASE_URL}/admin/categories/${categoryId}`, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};

export const updateCategory = async (categoryId, category) => {
  return await axios.put(`${BASE_URL}/admin/categories/${categoryId}`, category, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` }
  });
};


export const fetchCategory = async () => {
  return await axios.get(`${BASE_URL}/categories`, {
    headers: { 'Authorization': `Bearer ${localStorage.getItem('token')}` } // required for USER/ADMIN role
  });
};
