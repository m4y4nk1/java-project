import React, { useContext } from 'react';
import { Navigate, Outlet } from 'react-router-dom';
import { AuthContext } from '../context/AuthContext';

const ProtectedRoute = ({ children }) => {
    const { isAuthenticated } = useContext(AuthContext);

    // If authorized, return children
    // If not, navigate to login page
    return isAuthenticated ? children : <Navigate to="/login" replace />;
};

export default ProtectedRoute;
