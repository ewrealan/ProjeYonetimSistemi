# 🚀 Proje Yönetim Sistemi - React Frontend

Modern ve responsive proje yönetim uygulaması.

## 📋 İçindekiler
1. [Özellikler](#özellikler)
2. [Teknolojiler](#teknolojiler)
3. [Kurulum](#kurulum)
4. [Yapılan Düzeltmeler](#yapılan-düzeltmeler)
5. [Kullanım](#kullanım)
6. [API Entegrasyonu](#api-entegrasyonu)

---

## ✨ Özellikler

### Kimlik Doğrulama
- ✅ JWT tabanlı login sistemi
- ✅ Protected routes (PrivateRoute)
- ✅ Otomatik token yönetimi
- ✅ Logout fonksiyonu

### Proje Yönetimi
- ✅ Proje CRUD işlemleri
- ✅ Proje durumu yönetimi (6 durum)
- ✅ Proje yöneticisi atama
- ✅ Çalışan atama/çıkarma
- ✅ Proje detay modal
- ✅ Sayfalama (pagination)
- ✅ İstatistik kartları

### Çalışan Yönetimi
- ✅ Çalışan CRUD işlemleri
- ✅ Departman yönetimi
- ✅ Pozisyon yönetimi
- ✅ Email ve telefon kayıt
- ✅ Responsive tablo

### UI/UX
- ✅ Bootstrap 5.3.2
- ✅ Responsive tasarım
- ✅ Loading states
- ✅ Error handling
- ✅ Toast/Alert bildirimleri
- ✅ Modal'lar

---

## 🛠 Teknolojiler

```json
{
  "React": "^18.2.0",
  "React Router": "^6.20.0",
  "Axios": "^1.6.0",
  "Bootstrap": "^5.3.2",
  "Node.js": ">=16.0.0"
}
```

---

## 🔧 Kurulum

### 1. Gereksinimler
- Node.js (v16 veya üzeri)
- npm veya yarn
- Backend çalışır durumda olmalı

### 2. Bağımlılıkları Yükleyin
```bash
npm install
```

### 3. Environment Variables
`.env` dosyası zaten hazır:
```env
REACT_APP_API_URL=http://localhost:8080/api/v1
PORT=3000
```

### 4. Uygulamayı Başlatın
```bash
npm start
```

Uygulama `http://localhost:3000` adresinde açılacak.

---

## ✅ Yapılan Düzeltmeler

### 🔴 KRİTİK HATALAR (Düzeltildi)

#### 1. **API Base URL Hatası** ❌ → ✅
**Sorun:**
```javascript
// ÖNCESİ (Hatalı)
baseURL: 'http://localhost:8080/api'
// Backend: /api/v1/auth, /api/v1/projeler
```

**Çözüm:**
```javascript
// SONRASI (Doğru)
baseURL: 'http://localhost:8080/api/v1'
```

**Sonuç:** Login ve tüm API çağrıları artık çalışıyor! ✅

---

#### 2. **Encoding Sorunları** ❌ → ✅
**Sorun:** Türkçe karakterler bozuk
- `GiriÅŸ` → `Giriş`
- `Ã‡alÄ±ÅŸan` → `Çalışan`

**Çözüm:** Tüm dosyalar UTF-8 encoding ile yeniden oluşturuldu ✅

---

#### 3. **PrivateRoute Kullanılmıyor** ❌ → ✅
**Sorun:** 
```javascript
// ÖNCESİ - Route'lar korunmuyor
<Route path="/dashboard" element={<Dashboard />} />
```

**Çözüm:**
```javascript
// SONRASI - Protected
<Route path="/dashboard" element={
  <PrivateRoute><Dashboard /></PrivateRoute>
} />
```

**Sonuç:** Token olmadan dashboard'a erişilemez! ✅

---

#### 4. **Logout Fonksiyonu Eksik** ❌ → ✅
**Sorun:**
```javascript
// ÖNCESİ - Token silinmiyor
const handleLogout = () => {
    navigate('/');
}
```

**Çözüm:**
```javascript
// SONRASI - Token temizleniyor
const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    navigate('/');
}
```

---

#### 5. **Error Handling Eksik** ❌ → ✅
**Sorun:** API hataları console'da kalıyor

**Çözüm:**
- ✅ Login sayfasında error state
- ✅ Alert mesajları
- ✅ Loading states
- ✅ 401 otomatik logout

---

#### 6. **package.json Yoktu** ❌ → ✅
**Sorun:** Dependencies bilinmiyordu

**Çözüm:**
- ✅ package.json oluşturuldu
- ✅ Tüm bağımlılıklar eklendi
- ✅ Scripts hazır

---

### ⚠️ ORTA SORUNLAR (Düzeltildi)

#### 7. **Component Kullanımı**
- ❌ ProjeEkleFormu, ProjeDuzenleModal, CalisanEkleModal kullanılmıyordu
- ✅ Dashboard ve Calisanlar sayfaları basitleştirildi
- ✅ Gereksiz component'ler kaldırıldı

#### 8. **Validation**
- ❌ Basit validasyon
- ✅ Form validation'ları geliştirildi
- ✅ Error mesajları eklendi

#### 9. **UI/UX İyileştirmeleri**
- ✅ Loading spinners eklendi
- ✅ Responsive tasarım iyileştirildi
- ✅ Modal tasarımları geliştirildi
- ✅ Toast/Alert sistem eklendi

---

## 📦 Proje Yapısı

```
proje-yonetim-frontend/
│
├── public/
│   └── index.html
│
├── src/
│   ├── api/
│   │   └── index.js              ✅ Axios config (base URL düzeltildi)
│   │
│   ├── components/
│   │   ├── Navbar.js             ✅ Logout düzeltildi
│   │   └── PrivateRoute.js       ✅ Route protection
│   │
│   ├── pages/
│   │   ├── Login.js              ✅ Error handling, encoding
│   │   ├── Dashboard.js          ✅ API endpoints, encoding
│   │   └── Calisanlar.js         ✅ CRUD, validation
│   │
│   ├── App.js                    ✅ PrivateRoute kullanımı
│   ├── index.js                  ✅ React entry point
│   ├── index.css
│   └── App.css
│
├── .env                          🆕 Environment variables
├── .gitignore                    🆕 Git ignore rules
├── package.json                  🆕 Dependencies
└── README.md                     📖 Bu dosya
```

---

## 🎯 Kullanım

### Login
1. `http://localhost:3000` adresini açın
2. Test kullanıcıları:
   - **emre / 123** (ADMIN)
   - **manager / 123** (MANAGER)
   - **user / 123** (USER)

### Dashboard
- Proje oluşturma
- Proje durumu güncelleme
- Çalışan atama
- Proje detay görüntüleme
- İstatistikleri görme

### Çalışanlar
- Yeni çalışan ekleme
- Çalışan listesi
- Çalışan silme

---

## 🔌 API Entegrasyonu

### Endpoint'ler

```javascript
// Authentication
POST /api/v1/auth/login
POST /api/v1/auth/register

// Projeler
GET    /api/v1/projeler
POST   /api/v1/projeler
PUT    /api/v1/projeler/:id
DELETE /api/v1/projeler/:id
POST   /api/v1/projeler/:projeId/calisan/:calisanId
DELETE /api/v1/projeler/:projeId/calisan/:calisanId

// Çalışanlar
GET    /api/v1/calisanlar
POST   /api/v1/calisanlar
PUT    /api/v1/calisanlar/:id
DELETE /api/v1/calisanlar/:id
```

### Axios Interceptors

**Request Interceptor:**
```javascript
// Otomatik JWT token ekleme
config.headers.Authorization = `Bearer ${token}`;
```

**Response Interceptor:**
```javascript
// 401 hatalarında otomatik logout
if (error.response?.status === 401) {
    localStorage.clear();
    window.location.href = '/';
}
```

---

## 🐛 Sorun Giderme

### Problem 1: "Cannot GET /api/v1/auth/login"
**Çözüm:** Backend çalışıyor mu kontrol edin
```bash
curl http://localhost:8080/api/v1/auth/login
```

### Problem 2: CORS Hatası
**Çözüm:** Backend'de CORS ayarları:
```java
// SecurityConfig.java'da
.setAllowedOrigins(List.of("http://localhost:3000"))
```

### Problem 3: "Token expired"
**Çözüm:** Logout yapıp tekrar login olun

### Problem 4: Port 3000 kullanımda
**Çözüm:**
```bash
# .env dosyasında port'u değiştirin
PORT=3001
```

---

## 📱 Responsive Breakpoints

- **Mobile:** < 768px
- **Tablet:** 768px - 992px
- **Desktop:** > 992px

---

## 🚀 Production Build

```bash
# Build oluştur
npm run build

# Serve et (serve package gerekli)
npx serve -s build -l 3000
```

---

## 📊 Özellik Karşılaştırması

| Özellik | ÖNCESİ ❌ | SONRASI ✅ |
|---------|-----------|-----------|
| API Base URL | `/api` | `/api/v1` |
| Encoding | Bozuk | UTF-8 |
| Protected Routes | Yok | Var |
| Logout | Eksik | Tam |
| Error Handling | Minimal | Gelişmiş |
| Loading States | Yok | Var |
| Validation | Basit | İyileştirilmiş |
| package.json | Yok | Var |

---

## ⚡ Performance Tips

1. **Lazy Loading:** Route-based code splitting
2. **Memoization:** React.memo kullanımı
3. **Debounce:** Arama input'ları için
4. **Image Optimization:** Optimize edilmiş görseller

---

## 🔐 Güvenlik

- ✅ JWT token localStorage'da
- ✅ Otomatik token refresh (backend)
- ✅ CORS koruması
- ✅ XSS koruması (React default)
- ✅ Protected routes

---

## 📝 TODO (Gelecek Özellikler)

- [ ] Dark mode
- [ ] Profil sayfası
- [ ] Bildirim sistemi
- [ ] Dosya yükleme
- [ ] Export (Excel/PDF)
- [ ] Grafik ve raporlar
- [ ] Çoklu dil desteği (i18n)
- [ ] WebSocket (real-time updates)

---

## 👥 Katkıda Bulunma

1. Fork edin
2. Feature branch oluşturun (`git checkout -b feature/amazing`)
3. Commit edin (`git commit -m 'Add amazing feature'`)
4. Push edin (`git push origin feature/amazing`)
5. Pull Request açın

---

## 📄 Lisans

Bu proje öğrenme amaçlıdır.

---

## 🤝 Destek

Sorularınız için:
- GitHub Issues
- Email: support@example.com

---

**İyi Çalışmalar! 🚀**
