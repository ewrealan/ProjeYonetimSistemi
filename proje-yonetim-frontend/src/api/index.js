import axios from 'axios';

// ✅ DÜZELTME: Backend /api/v1 kullanıyor
const api = axios.create({
    baseURL: 'http://localhost:8080/api/v1'  // /api/v1 olarak düzeltildi
});

// JWT Token Interceptor
api.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem('token');
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
    },
    (error) => {
        return Promise.reject(error);
    }
);

// Response Interceptor (Error Handling)
api.interceptors.response.use(
    (response) => response,
    (error) => {
        if (error.response?.status === 401) {
            // Token geçersiz veya yok
            localStorage.removeItem('token');
            localStorage.removeItem('username');
            window.location.href = '/';
        }
        return Promise.reject(error);
    }
);

export default api;
