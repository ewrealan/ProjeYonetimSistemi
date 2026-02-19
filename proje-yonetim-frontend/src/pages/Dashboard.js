import React, { useEffect, useState } from 'react';
import Navbar from '../components/Navbar';
import api from '../api';

const Dashboard = () => {
    const [projeler, setProjeler] = useState([]);
    const [calisanlar, setCalisanlar] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');
    const [currentPage, setCurrentPage] = useState(1);
    const itemsPerPage = 6;
    const [selectedProjectForModal, setSelectedProjectForModal] = useState(null);

    const DURUMLAR = [
        { key: "YENI", label: "YENİ", color: "primary" },
        { key: "DEVAM_EDIYOR", label: "DEVAM EDİYOR", color: "warning" },
        { key: "BEKLEMEDE", label: "BEKLEMEDE", color: "secondary" },
        { key: "TEST_ASAMASINDA", label: "TEST AŞAMASINDA", color: "info" },
        { key: "TAMAMLANDI", label: "TAMAMLANDI", color: "success" },
        { key: "IPTAL_EDILDI", label: "İPTAL EDİLDİ", color: "danger" }
    ];

    const [newProject, setNewProject] = useState({
        baslik: '',
        aciklama: '',
        durum: 'YENI',
        baslangicTarihi: '',
        bitisTarihi: '',
        yoneticiId: ''
    });

    useEffect(() => {
        fetchData();
    }, []);

    const fetchData = async () => {
        try {
            setError('');
            const [projeRes, calisanRes] = await Promise.all([
                api.get('/projeler'),
                api.get('/calisanlar')
            ]);
            setProjeler(projeRes.data);
            setCalisanlar(calisanRes.data);
        } catch (e) {
            console.error(e);
            setError('Veriler yüklenirken hata oluştu.');
        } finally {
            setLoading(false);
        }
    };

    const handleAddProject = async (e) => {
        e.preventDefault();
        setError('');

        if (!newProject.baslik || !newProject.baslangicTarihi || !newProject.bitisTarihi) {
            setError('Başlık ve tarihler zorunludur!');
            return;
        }

        try {
            await api.post('/projeler', {
                ...newProject,
                yoneticiId: newProject.yoneticiId ? Number(newProject.yoneticiId) : null
            });
            setNewProject({
                baslik: '',
                aciklama: '',
                durum: 'YENI',
                baslangicTarihi: '',
                bitisTarihi: '',
                yoneticiId: ''
            });
            fetchData();
            alert("✅ Proje Eklendi!");
        } catch (err) {
            console.error(err);
            setError(err.response?.data?.message || "Proje eklenemedi.");
        }
    };

    const handleDeleteProject = async (id) => {
        if (window.confirm("Bu projeyi silmek istediğinize emin misiniz?")) {
            try {
                await api.delete(`/projeler/${id}`);
                fetchData();
                alert("✅ Proje silindi.");
            } catch (e) {
                alert("❌ Proje silinemedi.");
            }
        }
    };

    const handleStatusUpdate = async (proje, newStatus) => {
        try {
            await api.put(`/projeler/${proje.id}`, {
                ...proje,
                durum: newStatus,
                yoneticiId: proje.yoneticiId || null
            });
            fetchData();
        } catch (e) {
            alert("Durum güncellenemedi!");
        }
    };

    const handleChangeManager = async (managerId) => {
        const payload = {
            ...selectedProjectForModal,
            yoneticiId: Number(managerId)
        };
        try {
            await api.put(`/projeler/${selectedProjectForModal.id}`, payload);
            fetchData();
            setSelectedProjectForModal(null);
            alert("👑 Yönetici Değiştirildi!");
        } catch (e) {
            alert("Hata!");
        }
    };

    const handleRemoveWorker = async (workerId) => {
        if (window.confirm("Çalışanı projeden çıkarmak istiyor musunuz?")) {
            try {
                await api.delete(`/projeler/${selectedProjectForModal.id}/calisan/${workerId}`);
                fetchData();
                setSelectedProjectForModal(null);
                alert("✅ Çalışan çıkarıldı.");
            } catch (e) {
                alert("Hata!");
            }
        }
    };

    const assignWorker = async (projeId, calisanId) => {
        if (!calisanId) return;
        try {
            await api.post(`/projeler/${projeId}/calisan/${calisanId}`);
            fetchData();
            alert("🔗 Çalışan atandı!");
        } catch (e) {
            alert("Atama başarısız.");
        }
    };

    // Pagination
    const currentProjects = projeler.slice(
        (currentPage - 1) * itemsPerPage,
        currentPage * itemsPerPage
    );
    const totalPages = Math.ceil(projeler.length / itemsPerPage);

    // Statistics - ✅ DÜZELTME: toplamEkip (boşluk yok)
    const stats = {
        total: projeler.length,
        tamamlanan: projeler.filter(p => p.durum === 'TAMAMLANDI').length,
        devamEden: projeler.filter(p => p.durum === 'DEVAM_EDIYOR').length,
        toplamEkip: calisanlar.length  // ✅ DÜZELTME: Boşluk kaldırıldı
    };

    if (loading) {
        return (
            <>
                <Navbar />
                <div className="container text-center mt-5">
                    <div className="spinner-border text-primary" role="status"></div>
                    <p className="mt-3">Veriler Yükleniyor...</p>
                </div>
            </>
        );
    }

    return (
        <>
            <Navbar />
            <div className="container pb-5">
                <h2 className="mb-4 fw-bold">📊 Dashboard & Proje Yönetimi</h2>

                {error && (
                    <div className="alert alert-danger alert-dismissible fade show">
                        {error}
                        <button type="button" className="btn-close" onClick={() => setError('')}></button>
                    </div>
                )}

                {/* İstatistikler */}
                <div className="row g-3 mb-4 text-center">
                    <div className="col-md-3">
                        <div className="card bg-primary text-white p-3 border-0 shadow-sm">
                            <h3>{stats.total}</h3>
                            <h6>Toplam Proje</h6>
                        </div>
                    </div>
                    <div className="col-md-3">
                        <div className="card bg-success text-white p-3 border-0 shadow-sm">
                            <h3>{stats.tamamlanan}</h3>
                            <h6>Tamamlanan</h6>
                        </div>
                    </div>
                    <div className="col-md-3">
                        <div className="card bg-warning text-white p-3 border-0 shadow-sm">
                            <h3>{stats.devamEden}</h3>
                            <h6>Devam Eden</h6>
                        </div>
                    </div>
                    <div className="col-md-3">
                        <div className="card bg-dark text-white p-3 border-0 shadow-sm">
                            <h3>{stats.toplamEkip}</h3>
                            <h6>Toplam Ekip</h6>
                        </div>
                    </div>
                </div>

                {/* Proje Ekleme Formu */}
                <div className="card p-4 shadow-sm border-0 mb-4">
                    <h5 className="text-primary mb-3">📂 Yeni Proje Oluştur</h5>
                    <form onSubmit={handleAddProject}>
                        <div className="row g-3">
                            <div className="col-md-6">
                                <input
                                    className="form-control"
                                    placeholder="Proje Başlığı *"
                                    value={newProject.baslik}
                                    onChange={e => setNewProject({...newProject, baslik: e.target.value})}
                                    required
                                />
                            </div>
                            <div className="col-md-3">
                                <select
                                    className="form-select"
                                    value={newProject.durum}
                                    onChange={e => setNewProject({...newProject, durum: e.target.value})}
                                >
                                    {DURUMLAR.map(d => (
                                        <option key={d.key} value={d.key}>{d.label}</option>
                                    ))}
                                </select>
                            </div>
                            <div className="col-md-3">
                                <select
                                    className="form-select"
                                    value={newProject.yoneticiId}
                                    onChange={e => setNewProject({...newProject, yoneticiId: e.target.value})}
                                >
                                    <option value="">Yönetici Seç...</option>
                                    {calisanlar.map(c => (
                                        <option key={c.id} value={c.id}>
                                            {c.ad} {c.soyad}
                                        </option>
                                    ))}
                                </select>
                            </div>
                            <div className="col-12">
                                <textarea
                                    className="form-control"
                                    placeholder="Açıklama"
                                    rows="2"
                                    value={newProject.aciklama}
                                    onChange={e => setNewProject({...newProject, aciklama: e.target.value})}
                                />
                            </div>
                            <div className="col-md-4">
                                <label className="form-label small">Başlangıç Tarihi *</label>
                                <input
                                    type="date"
                                    className="form-control"
                                    value={newProject.baslangicTarihi}
                                    onChange={e => setNewProject({...newProject, baslangicTarihi: e.target.value})}
                                    required
                                />
                            </div>
                            <div className="col-md-4">
                                <label className="form-label small">Bitiş Tarihi *</label>
                                <input
                                    type="date"
                                    className="form-control"
                                    value={newProject.bitisTarihi}
                                    onChange={e => setNewProject({...newProject, bitisTarihi: e.target.value})}
                                    required
                                />
                            </div>
                            <div className="col-md-4 d-flex align-items-end">
                                <button className="btn btn-primary w-100 fw-bold" type="submit">
                                    💾 Projeyi Kaydet
                                </button>
                            </div>
                        </div>
                    </form>
                </div>

                {/* Proje Listesi */}
                <div className="card shadow-sm border-0">
                    <div className="card-header bg-white py-3">
                        <h5 className="mb-0">📋 Proje Listesi</h5>
                    </div>
                    <div className="card-body p-0">
                        <div className="table-responsive">
                            <table className="table table-hover align-middle mb-0">
                                <thead className="table-light">
                                    <tr>
                                        <th>Proje</th>
                                        <th>Yönetici</th>
                                        <th>Durum</th>
                                        <th>Ekip</th>
                                        <th className="text-center">İşlem</th>
                                        <th>Personel Ata</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    {currentProjects.length > 0 ? (
                                        currentProjects.map(p => {
                                            const yonetici = calisanlar.find(c => c.id === p.yoneticiId);
                                            const durum = DURUMLAR.find(d => d.key === p.durum);

                                            return (
                                                <tr key={p.id}>
                                                    <td>
                                                        <strong>{p.baslik}</strong>
                                                        <br />
                                                        <small className="text-muted">
                                                            {p.aciklama?.substring(0, 50)}...
                                                        </small>
                                                    </td>
                                                    <td>
                                                        <span className="badge bg-secondary">
                                                            {yonetici ? `${yonetici.ad} ${yonetici.soyad}` : 'Belirtilmemiş'}
                                                        </span>
                                                    </td>
                                                    <td>
                                                        <select
                                                            className={`form-select form-select-sm bg-${durum?.color} text-white`}
                                                            value={p.durum}
                                                            onChange={e => handleStatusUpdate(p, e.target.value)}
                                                        >
                                                            {DURUMLAR.map(d => (
                                                                <option key={d.key} value={d.key} className="bg-white text-dark">
                                                                    {d.label}
                                                                </option>
                                                            ))}
                                                        </select>
                                                    </td>
                                                    <td>
                                                        <span className="badge bg-info text-dark">
                                                            {p.calisanlar?.length || 0} kişi
                                                        </span>
                                                    </td>
                                                    <td className="text-center">
                                                        <button
                                                            className="btn btn-sm btn-outline-info me-1"
                                                            onClick={() => setSelectedProjectForModal(p)}
                                                            title="Detay"
                                                        >
                                                            👁️
                                                        </button>
                                                        <button
                                                            className="btn btn-sm btn-outline-danger"
                                                            onClick={() => handleDeleteProject(p.id)}
                                                            title="Sil"
                                                        >
                                                            🗑️
                                                        </button>
                                                    </td>
                                                    <td>
                                                        <select
                                                            className="form-select form-select-sm"
                                                            onChange={e => assignWorker(p.id, e.target.value)}
                                                            value=""
                                                        >
                                                            <option value="">+ Ekle</option>
                                                            {calisanlar.map(c => (
                                                                <option key={c.id} value={c.id}>
                                                                    {c.ad} {c.soyad}
                                                                </option>
                                                            ))}
                                                        </select>
                                                    </td>
                                                </tr>
                                            );
                                        })
                                    ) : (
                                        <tr>
                                            <td colSpan="6" className="text-center py-4 text-muted">
                                                Henüz proje yok. Yukarıdaki formdan yeni proje ekleyebilirsiniz.
                                            </td>
                                        </tr>
                                    )}
                                </tbody>
                            </table>
                        </div>
                    </div>

                    {/* Pagination */}
                    {totalPages > 1 && (
                        <div className="card-footer bg-white">
                            <nav>
                                <ul className="pagination justify-content-center mb-0">
                                    {[...Array(totalPages)].map((_, i) => (
                                        <li
                                            key={i}
                                            className={`page-item ${currentPage === i + 1 ? 'active' : ''}`}
                                        >
                                            <button
                                                className="page-link"
                                                onClick={() => setCurrentPage(i + 1)}
                                            >
                                                {i + 1}
                                            </button>
                                        </li>
                                    ))}
                                </ul>
                            </nav>
                        </div>
                    )}
                </div>

                {/* Proje Detay Modal */}
                {selectedProjectForModal && (
                    <div
                        className="modal show d-block"
                        style={{ backgroundColor: 'rgba(0,0,0,0.5)' }}
                        onClick={() => setSelectedProjectForModal(null)}
                    >
                        <div
                            className="modal-dialog modal-dialog-centered modal-lg"
                            onClick={e => e.stopPropagation()}
                        >
                            <div className="modal-content">
                                <div className="modal-header">
                                    <h5 className="modal-title">
                                        📋 {selectedProjectForModal.baslik}
                                    </h5>
                                    <button
                                        className="btn-close"
                                        onClick={() => setSelectedProjectForModal(null)}
                                    ></button>
                                </div>
                                <div className="modal-body">
                                    <p className="text-muted">
                                        {selectedProjectForModal.aciklama}
                                    </p>

                                    <div className="mb-3">
                                        <label className="fw-bold small">Yönetici Değiştir:</label>
                                        <select
                                            className="form-select"
                                            onChange={e => handleChangeManager(e.target.value)}
                                        >
                                            <option value="">Seçiniz...</option>
                                            {calisanlar.map(c => (
                                                <option key={c.id} value={c.id}>
                                                    {c.ad} {c.soyad}
                                                </option>
                                            ))}
                                        </select>
                                    </div>

                                    <h6 className="fw-bold border-bottom pb-2">Proje Ekibi:</h6>
                                    {selectedProjectForModal.calisanlar && selectedProjectForModal.calisanlar.length > 0 ? (
                                        <ul className="list-group">
                                            {selectedProjectForModal.calisanlar.map(w => (
                                                <li
                                                    key={w.id}
                                                    className="list-group-item d-flex justify-content-between align-items-center"
                                                >
                                                    <span>
                                                        <strong>{w.ad} {w.soyad}</strong>
                                                        {w.departman && (
                                                            <small className="text-muted ms-2">
                                                                ({w.departman})
                                                            </small>
                                                        )}
                                                    </span>
                                                    <button
                                                        className="btn btn-sm btn-outline-danger"
                                                        onClick={() => handleRemoveWorker(w.id)}
                                                    >
                                                        ❌ Çıkar
                                                    </button>
                                                </li>
                                            ))}
                                        </ul>
                                    ) : (
                                        <p className="text-muted fst-italic">
                                            Henüz ekip üyesi atanmamış.
                                        </p>
                                    )}
                                </div>
                                <div className="modal-footer">
                                    <button
                                        className="btn btn-secondary"
                                        onClick={() => setSelectedProjectForModal(null)}
                                    >
                                        Kapat
                                    </button>
                                </div>
                            </div>
                        </div>
                    </div>
                )}
            </div>
        </>
    );
};

export default Dashboard;