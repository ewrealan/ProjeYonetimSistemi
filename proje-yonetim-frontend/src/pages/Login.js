import React, { useState } from 'react';
import api from '../api';
import { useNavigate } from 'react-router-dom';

const Login = () => {
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError('');

        try {
            // ✅ Backend: /api/v1/auth/login
            const response = await api.post('/auth/login', { username, password });
            
            // Token'ı kaydet
            localStorage.setItem('token', response.data.token);
            localStorage.setItem('username', response.data.username);
            
            // Dashboard'a yönlendir
            navigate('/dashboard');
        } catch (error) {
            console.error('Login error:', error);
            
            // Hata mesajını göster
            if (error.response?.status === 401) {
                setError('Kullanıcı adı veya şifre hatalı!');
            } else if (error.response?.data?.message) {
                setError(error.response.data.message);
            } else {
                setError('Giriş yapılamadı. Lütfen tekrar deneyin.');
            }
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="container d-flex justify-content-center align-items-center" style={{ minHeight: '100vh' }}>
            <div className="card shadow-lg p-4 border-0" style={{ width: '450px' }}>
                {/* Header */}
                <div className="text-center mb-4">
                    <h2 className="fw-bold text-primary">🚀 Proje Yönetim</h2>
                    <p className="text-muted">Hesabınıza giriş yapın</p>
                </div>

                {/* Error Alert */}
                {error && (
                    <div className="alert alert-danger alert-dismissible fade show" role="alert">
                        <strong>Hata!</strong> {error}
                        <button 
                            type="button" 
                            className="btn-close" 
                            onClick={() => setError('')}
                        ></button>
                    </div>
                )}

                {/* Login Form */}
                <form onSubmit={handleLogin}>
                    <div className="mb-3">
                        <label className="form-label">Kullanıcı Adı</label>
                        <input 
                            type="text" 
                            className="form-control" 
                            placeholder="Kullanıcı adınızı girin"
                            value={username}
                            onChange={(e) => setUsername(e.target.value)} 
                            required 
                            disabled={loading}
                        />
                    </div>
                    
                    <div className="mb-3">
                        <label className="form-label">Şifre</label>
                        <input 
                            type="password" 
                            className="form-control" 
                            placeholder="Şifrenizi girin"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)} 
                            required 
                            disabled={loading}
                        />
                    </div>

                    <button 
                        type="submit" 
                        className="btn btn-primary w-100 fw-bold"
                        disabled={loading}
                    >
                        {loading ? (
                            <>
                                <span className="spinner-border spinner-border-sm me-2" role="status"></span>
                                Giriş yapılıyor...
                            </>
                        ) : (
                            'Giriş Yap'
                        )}
                    </button>
                </form>

                {/* Test Kullanıcıları Info */}
                <div className="mt-4 p-3 bg-light rounded">
                    <small className="text-muted d-block mb-2">
                        <strong>Test Kullanıcıları:</strong>
                    </small>
                    <small className="text-muted d-block">👤 emre / 123 (ADMIN)</small>
                    <small className="text-muted d-block">👤 manager / 123 (MANAGER)</small>
                    <small className="text-muted d-block">👤 user / 123 (USER)</small>
                </div>
            </div>
        </div>
    );
};

export default Login;
