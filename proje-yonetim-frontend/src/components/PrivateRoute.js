import React from 'react';
import { Navigate } from 'react-router-dom';

const PrivateRoute = ({ children }) => {
    const token = localStorage.getItem('token');
    
    // Token yoksa login'e yönlendir
    if (!token) {
        return <Navigate to="/" replace />;
    }
    
    // Token varsa içeriği göster
    return children;
};

export default PrivateRoute;
