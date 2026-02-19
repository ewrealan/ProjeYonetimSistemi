import React from 'react';
import { Link, useNavigate } from 'react-router-dom';

const Navbar = () => {
    const navigate = useNavigate();
    const username = localStorage.getItem('username');

    const handleLogout = () => {
        if (window.confirm('Çıkış yapmak istediğinize emin misiniz?')) {
            // ✅ DÜZELTME: Token ve kullanıcı bilgilerini sil
            localStorage.removeItem('token');
            localStorage.removeItem('username');
            
            // Login sayfasına yönlendir
            navigate('/');
        }
    };

    return (
        <nav className="navbar navbar-expand-lg navbar-dark bg-dark mb-4 shadow">
            <div className="container">
                <Link className="navbar-brand fw-bold" to="/dashboard">
                    🚀 Proje Yönetim Sistemi
                </Link>
                
                <button 
                    className="navbar-toggler" 
                    type="button" 
                    data-bs-toggle="collapse" 
                    data-bs-target="#navbarNav"
                >
                    <span className="navbar-toggler-icon"></span>
                </button>
                
                <div className="collapse navbar-collapse" id="navbarNav">
                    <ul className="navbar-nav me-auto">
                        <li className="nav-item">
                            <Link className="nav-link" to="/dashboard">
                                📊 Panel & Projeler
                            </Link>
                        </li>
                        <li className="nav-item">
                            <Link className="nav-link" to="/calisanlar">
                                👥 Çalışanlar
                            </Link>
                        </li>
                    </ul>
                    
                    <div className="d-flex align-items-center">
                        {username && (
                            <span className="text-white me-3">
                                👤 <strong>{username}</strong>
                            </span>
                        )}
                        <button 
                            className="btn btn-outline-danger btn-sm" 
                            onClick={handleLogout}
                        >
                            🚪 Çıkış Yap
                        </button>
                    </div>
                </div>
            </div>
        </nav>
    );
};

export default Navbar;
