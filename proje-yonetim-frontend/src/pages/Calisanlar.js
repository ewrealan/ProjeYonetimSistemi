import React, { useEffect, useState } from 'react';
import Navbar from '../components/Navbar';
import api from '../api';

const Calisanlar = () => {
    const [calisanlar, setCalisanlar] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');
    const [newWorker, setNewWorker] = useState({ 
        ad: '', 
        soyad: '', 
        email: '',
        telefon: '',
        departman: '', 
        pozisyon: '' 
    });

    const DEPARTMANLAR = [
        "Yazılım Geliştirme", 
        "İnsan Kaynakları", 
        "Muhasebe & Finans", 
        "Pazarlama", 
        "Satış", 
        "Yönetim", 
        "Ar-Ge",
        "Operasyon"
    ];

    const POZISYONLAR = [
        "Geliştirici",
        "Kıdemli Geliştirici",
        "Analist",
        "Test Uzmanı",
        "Proje Yöneticisi",
        "Stajyer",
        "Uzman",
        "Müdür"
    ];

    useEffect(() => { 
        fetchCalisanlar(); 
    }, []);

    const fetchCalisanlar = async () => {
        try {
            setError('');
            const res = await api.get('/calisanlar');
            setCalisanlar(res.data);
        } catch (error) {
            console.error("Hata:", error);
            setError('Çalışanlar yüklenirken hata oluştu.');
        } finally {
            setLoading(false);
        }
    };

    const handleAddWorker = async (e) => {
        e.preventDefault();
        setError('');

        // Validation
        if (!newWorker.email || !newWorker.ad || !newWorker.soyad) {
            setError('Ad, Soyad ve Email zorunludur!');
            return;
        }

        try {
            await api.post('/calisanlar', newWorker);
            setNewWorker({ 
                ad: '', 
                soyad: '', 
                email: '',
                telefon: '',
                departman: '', 
                pozisyon: '' 
            });
            fetchCalisanlar();
            alert("✅ Çalışan başarıyla eklendi!");
        } catch (error) {
            console.error("Hata detayı:", error.response?.data);
            
            if (error.response?.data?.message) {
                setError(error.response.data.message);
            } else if (error.response?.data) {
                // Validation errors
                const errors = Object.entries(error.response.data)
                    .map(([key, value]) => `${key}: ${value}`)
                    .join(', ');
                setError(errors);
            } else {
                setError("Çalışan eklenirken hata oluştu.");
            }
        }
    };

    const handleDeleteWorker = async (id) => {
        if (window.confirm("Bu çalışanı silmek istediğinize emin misiniz?")) {
            try {
                await api.delete(`/calisanlar/${id}`);
                fetchCalisanlar();
                alert("✅ Çalışan silindi.");
            } catch (error) {
                console.error(error);
                alert("❌ Silinemedi. Çalışan bir projeye atanmış olabilir.");
            }
        }
    };

    if (loading) {
        return (
            <>
                <Navbar />
                <div className="container text-center mt-5">
                    <div className="spinner-border text-primary" role="status">
                        <span className="visually-hidden">Yükleniyor...</span>
                    </div>
                    <p className="mt-3">Çalışanlar yükleniyor...</p>
                </div>
            </>
        );
    }

    return (
        <>
            <Navbar />
            <div className="container">
                <h2 className="mb-4 fw-bold">👥 Çalışan Yönetimi</h2>

                {error && (
                    <div className="alert alert-danger alert-dismissible fade show" role="alert">
                        {error}
                        <button type="button" className="btn-close" onClick={() => setError('')}></button>
                    </div>
                )}

                <div className="row">
                    {/* Çalışan Ekleme Formu */}
                    <div className="col-md-4 mb-4">
                        <div className="card p-4 shadow-sm border-0">
                            <h5 className="text-primary mb-3">👤 Yeni Çalışan Ekle</h5>
                            <form onSubmit={handleAddWorker}>
                                <input 
                                    className="form-control mb-2" 
                                    placeholder="Ad *" 
                                    value={newWorker.ad} 
                                    onChange={e => setNewWorker({...newWorker, ad: e.target.value})} 
                                    required 
                                />
                                <input 
                                    className="form-control mb-2" 
                                    placeholder="Soyad *" 
                                    value={newWorker.soyad} 
                                    onChange={e => setNewWorker({...newWorker, soyad: e.target.value})} 
                                    required 
                                />
                                <input 
                                    className="form-control mb-2" 
                                    placeholder="Email *" 
                                    type="email" 
                                    value={newWorker.email} 
                                    onChange={e => setNewWorker({...newWorker, email: e.target.value})} 
                                    required 
                                />
                                <input 
                                    className="form-control mb-2" 
                                    placeholder="Telefon (Opsiyonel)" 
                                    value={newWorker.telefon} 
                                    onChange={e => setNewWorker({...newWorker, telefon: e.target.value})} 
                                />
                                <select 
                                    className="form-select mb-2" 
                                    value={newWorker.departman} 
                                    onChange={e => setNewWorker({...newWorker, departman: e.target.value})}
                                >
                                    <option value="">Departman Seçiniz...</option>
                                    {DEPARTMANLAR.map(dep => (
                                        <option key={dep} value={dep}>{dep}</option>
                                    ))}
                                </select>
                                <select 
                                    className="form-select mb-3" 
                                    value={newWorker.pozisyon} 
                                    onChange={e => setNewWorker({...newWorker, pozisyon: e.target.value})}
                                >
                                    <option value="">Pozisyon Seçiniz...</option>
                                    {POZISYONLAR.map(poz => (
                                        <option key={poz} value={poz}>{poz}</option>
                                    ))}
                                </select>
                                <button className="btn btn-primary w-100 fw-bold">
                                    💾 Kaydet
                                </button>
                            </form>
                        </div>
                    </div>

                    {/* Çalışan Listesi */}
                    <div className="col-md-8">
                        <div className="card shadow-sm border-0">
                            <div className="card-header bg-white py-3">
                                <h5 className="mb-0">
                                    📋 Personel Listesi ({calisanlar.length})
                                </h5>
                            </div>
                            <div className="card-body p-0">
                                <div className="table-responsive">
                                    <table className="table table-hover mb-0">
                                        <thead className="table-light">
                                            <tr>
                                                <th>#</th>
                                                <th>Ad Soyad</th>
                                                <th>Email</th>
                                                <th>Telefon</th>
                                                <th>Departman</th>
                                                <th>Pozisyon</th>
                                                <th className="text-center">İşlem</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            {calisanlar.length > 0 ? (
                                                calisanlar.map(c => (
                                                    <tr key={c.id}>
                                                        <td>{c.id}</td>
                                                        <td className="fw-bold">
                                                            {c.ad} {c.soyad}
                                                        </td>
                                                        <td className="text-muted">{c.email}</td>
                                                        <td className="text-muted">{c.telefon || '-'}</td>
                                                        <td>
                                                            <span className="badge bg-secondary">
                                                                {c.departman || 'Belirtilmemiş'}
                                                            </span>
                                                        </td>
                                                        <td>
                                                            <span className="badge bg-info text-dark">
                                                                {c.pozisyon || 'Belirtilmemiş'}
                                                            </span>
                                                        </td>
                                                        <td className="text-center">
                                                            <button 
                                                                className="btn btn-sm btn-outline-danger" 
                                                                onClick={() => handleDeleteWorker(c.id)}
                                                            >
                                                                🗑️ Sil
                                                            </button>
                                                        </td>
                                                    </tr>
                                                ))
                                            ) : (
                                                <tr>
                                                    <td colSpan="7" className="text-center py-4 text-muted">
                                                        Henüz kayıtlı çalışan yok.
                                                    </td>
                                                </tr>
                                            )}
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </>
    );
};

export default Calisanlar;
