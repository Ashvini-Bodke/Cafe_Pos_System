import { Route, Routes, useLocation, Navigate } from 'react-router-dom';
import './App.css'

import Home from './Pages/Home/Home.jsx';
import Items from './Pages/Items/Items';
import Explore from './Pages/Explore/Explore.jsx';
import Category from './Pages/Categories/Category.jsx';
import User from './Pages/Users/User.jsx';
import Menubar from './Components/Menubar/Menubar';

import { Toaster } from "react-hot-toast";
import Login from './Pages/Login/Login.jsx';
import OrderHistory from './Pages/OrderHistory/OrderHistory';
import { useContext } from 'react';
import { AppContext } from './Context/AppContext.jsx';
import NotFound from './Pages/NotFound/NotFound.jsx';
import Register from "./Pages/Register/Register";


function App() {
  const location = useLocation(); // fixed spelling
  const { auth } = useContext(AppContext);

  const LoginRoute = ({ element }) => {
    if (auth.token) {
      return <Navigate to="/home" replace />;
    }
    return element;
  };

  const ProtectedRoute = ({ element, allowedRoles }) => { // capitalized
    if (!auth.token) {
      return <Navigate to="/login" replace />;
    }
    if (allowedRoles && !allowedRoles.includes(auth.role)) {
      return <Navigate to="/home" replace />;
    }
    return element;
  };

  const AdminOrNoLoginRoute = ({ element }) => {
  if (auth.token && auth.role !== "ROLE_ADMIN") {
    // Normal user logged in → register access nahi
    return <Navigate to="/home" replace />;
  }
  // Agar admin logged in ya admin login nahi hai → register access
  return element;
};



  return (
    <>
      {location.pathname !== "/login" &&  location.pathname !== "/register"  && <Menubar />}

      <Toaster />

      <Routes>
        <Route path="/" element={<Home />} />
         <Route path="*" element={<NotFound />} />
        <Route path="/home" element={<Home />} />
        <Route path="/explore" element={<Explore />} />
       
        


        <Route path="/items" element={<ProtectedRoute element={<Items />} allowedRoles={['ROLE_ADMIN']} />} />
        <Route path="/categories" element={<ProtectedRoute element={<Category />} allowedRoles={['ROLE_ADMIN']} />} />
        <Route path="/users" element={<ProtectedRoute element={<User />} allowedRoles={['ROLE_ADMIN']} />} />
        

        <Route path="/register" element={<AdminOrNoLoginRoute element={<Register />} />}/>



        <Route path="/login" element={<LoginRoute element={<Login />} />} />
        <Route path="/orders" element={<OrderHistory />} />
      </Routes>
    </>
  );
}

export default App;
