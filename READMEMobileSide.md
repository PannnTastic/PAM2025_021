# KMTI Event & Merchandise Mobile Application

## 📋 Informasi Proyek

| Aspek | Detail |
|-------|--------|
| **Nama Aplikasi** | KMTI Event & Merchandise |
| **Platform** | Android (Native) |
| **Bahasa Pemrograman** | Kotlin |
| **UI Framework** | Jetpack Compose (Material 3) |
| **Minimum SDK** | Android 7.0 (API 24) |
| **Target SDK** | Android 14 (API 36) |
| **Versi Aplikasi** | 1.0.0 |

---

## 🎯 Deskripsi Aplikasi

KMTI Event & Merchandise adalah aplikasi mobile Android yang dikembangkan sebagai platform resmi **Keluarga Mahasiswa Teknologi Informasi (KMTI)** untuk:

1. **Penjualan Tiket Event** - Mengelola dan menjual tiket acara yang diselenggarakan oleh KMTI
2. **Penjualan Merchandise** - Menyediakan platform e-commerce untuk merchandise resmi KMTI
3. **Manajemen Transaksi** - Mengelola seluruh transaksi pembelian tiket dan merchandise

### Target Pengguna
- **Mahasiswa** - Sebagai pembeli tiket event dan merchandise
- **Masyarakat Umum** - Sebagai pembeli tiket event dan merchandise
- **Administrator KMTI** - Sebagai pengelola konten dan transaksi

---

## 🏗️ Arsitektur Aplikasi

### Pola Arsitektur: MVVM + Clean Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        UI Layer                              │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │   Screens   │  │   Theme     │  │     Navigation      │  │
│  │  (Compose)  │  │  (Material3)│  │    (NavGraph)       │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
├─────────────────────────────────────────────────────────────┤
│                    ViewModel Layer                           │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │AuthViewModel│  │EventViewModel│ │TransactionViewModel │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
├─────────────────────────────────────────────────────────────┤
│                    Repository Layer                          │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │AuthRepository│ │EventRepository│ │TransactionRepository│  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
├─────────────────────────────────────────────────────────────┤
│                      Data Layer                              │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │  ApiService │  │   Models    │  │     DataStore       │  │
│  │  (Retrofit) │  │   (Data)    │  │   (Preferences)     │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

---

## 📁 Struktur Project

```
app/src/main/java/com/example/projekakhir/
├── KMTIApplication.kt          # Application class untuk Hilt
├── MainActivity.kt             # Main Activity (Single Activity)
│
├── data/                       # Data Layer
│   ├── model/                  # Data Models
│   │   ├── AuthResponse.kt     # Model untuk response autentikasi
│   │   ├── Category.kt         # Model kategori event
│   │   ├── CheckoutRequest.kt  # Request body checkout
│   │   ├── Event.kt            # Model event
│   │   ├── LoginRequest.kt     # Request body login
│   │   ├── Merchandise.kt      # Model merchandise
│   │   ├── RegisterRequest.kt  # Request body register
│   │   ├── Statistics.kt       # Model statistik admin
│   │   ├── Transaction.kt      # Model transaksi
│   │   ├── UpdateStatusRequest.kt # Request update status
│   │   └── User.kt             # Model user
│   │
│   ├── remote/                 # Remote Data Source
│   │   └── ApiService.kt       # Retrofit API Interface
│   │
│   └── repository/             # Repositories
│       ├── AuthRepository.kt   # Repository autentikasi
│       ├── CategoryRepository.kt # Repository kategori
│       ├── EventRepository.kt  # Repository event
│       ├── MerchRepository.kt  # Repository merchandise
│       └── TransactionRepository.kt # Repository transaksi
│
├── di/                         # Dependency Injection
│   └── AppModule.kt            # Hilt Module
│
├── navigation/                 # Navigation
│   ├── NavGraph.kt             # Navigation Graph
│   └── Routes.kt               # Route definitions
│
├── ui/                         # UI Layer
│   ├── screens/                # Composable Screens
│   │   ├── auth/               # Authentication Screens
│   │   │   ├── SplashScreen.kt
│   │   │   ├── LoginScreen.kt
│   │   │   └── RegisterScreen.kt
│   │   │
│   │   ├── user/               # User Role Screens
│   │   │   ├── UserHomeScreen.kt
│   │   │   ├── EventsScreen.kt
│   │   │   ├── EventsDetailScreen.kt
│   │   │   ├── MerchScreen.kt
│   │   │   ├── MerchDetailScreen.kt
│   │   │   ├── CheckoutScreen.kt
│   │   │   ├── MyTransactionsScreen.kt
│   │   │   └── ProfileScreen.kt
│   │   │
│   │   └── admin/              # Admin Role Screens
│   │       ├── AdminDashboardScreen.kt
│   │       ├── ManageEventScreen.kt
│   │       ├── CreateEventScreen.kt
│   │       ├── EditEventsScreen.kt
│   │       ├── ManageMerchScreen.kt
│   │       ├── CreateMerchScreen.kt
│   │       ├── EditMerchScreen.kt
│   │       ├── ManageCategoriesScreen.kt
│   │       ├── CreateCategoryScreen.kt
│   │       ├── EditCategoryScreen.kt
│   │       ├── ManageTransactionsScreen.kt
│   │       └── TransactionDetailScreen.kt
│   │
│   ├── theme/                  # Theming
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   │
│   └── viewmodel/              # ViewModels
│       ├── AuthViewModel.kt
│       ├── CategoryViewModel.kt
│       ├── EventViewModel.kt
│       ├── MerchViewModel.kt
│       └── TransactionViewModel.kt
│
└── utils/                      # Utilities
    ├── ApiResponse.kt          # Generic API Response wrapper
    ├── DataStoreManager.kt     # DataStore helper
    └── Resource.kt             # Resource state wrapper
```

---

## 🛠️ Tech Stack

### Core
| Teknologi | Versi | Fungsi |
|-----------|-------|--------|
| Kotlin | 2.0.21 | Bahasa pemrograman utama |
| Jetpack Compose | BOM 2024.11.00 | Modern UI toolkit |
| Material 3 | Latest | Design system |

### Architecture Components
| Teknologi | Versi | Fungsi |
|-----------|-------|--------|
| ViewModel | 2.8.7 | State management |
| Navigation Compose | 2.8.4 | In-app navigation |
| DataStore | 1.1.1 | Local preferences storage |
| Hilt | 2.52 | Dependency injection |

### Networking
| Teknologi | Versi | Fungsi |
|-----------|-------|--------|
| Retrofit | 2.11.0 | HTTP client |
| OkHttp | 4.12.0 | HTTP interceptor & logging |
| Gson | 2.11.0 | JSON serialization |

### Async & Image
| Teknologi | Versi | Fungsi |
|-----------|-------|--------|
| Coroutines | 1.9.0 | Asynchronous programming |
| Coil | 2.7.0 | Image loading |

### UI Utilities
| Teknologi | Versi | Fungsi |
|-----------|-------|--------|
| Accompanist | 0.36.0 | Swipe refresh, System UI, Permissions |
| Material Icons Extended | - | Extended icon set |

---

## 👥 Fitur Berdasarkan Role

### 🔐 Authentication (Semua Pengguna)

| No | Fitur | Deskripsi |
|----|-------|-----------|
| 1 | Splash Screen | Pengecekan token & auto-login |
| 2 | Login | Autentikasi dengan email & password |
| 3 | Register | Pendaftaran akun baru |
| 4 | Logout | Keluar dari aplikasi |

### 👤 User Role (Mahasiswa/Umum)

| No | Fitur | Deskripsi |
|----|-------|-----------|
| 1 | Home | Menampilkan featured events & new merchandise |
| 2 | Events List | Daftar semua event dengan pencarian |
| 3 | Event Detail | Detail event dengan opsi pembelian tiket |
| 4 | Merchandise List | Daftar merchandise dengan pencarian |
| 5 | Merchandise Detail | Detail merchandise dengan pilihan ukuran |
| 6 | Checkout | Proses pembelian tiket/merchandise |
| 7 | My Transactions | Riwayat transaksi pengguna |
| 8 | Profile | Informasi profil pengguna |

### 👨‍💼 Admin Role (Administrator)

| No | Fitur | Deskripsi |
|----|-------|-----------|
| 1 | Dashboard | Statistik transaksi (Total, Success, Pending, Failed) |
| 2 | Manage Events | CRUD operasi untuk event |
| 3 | Manage Merchandise | CRUD operasi untuk merchandise |
| 4 | Manage Categories | CRUD operasi untuk kategori |
| 5 | Manage Transactions | Lihat & update status transaksi |
| 6 | Transaction Detail | Detail lengkap transaksi |

---

## 🔗 API Endpoints

### Base URL
```
http://10.0.2.2:8000/api (Emulator)
http://<IP_ADDRESS>:8000/api (Device)
```

### Authentication
| Method | Endpoint | Deskripsi | Auth |
|--------|----------|-----------|------|
| POST | `/login` | Login pengguna | ❌ |
| POST | `/register` | Registrasi pengguna | ❌ |
| POST | `/logout` | Logout pengguna | ✅ |
| GET | `/user` | Get current user | ✅ |

### Events (Public)
| Method | Endpoint | Deskripsi | Auth |
|--------|----------|-----------|------|
| GET | `/events` | Daftar semua event | ❌ |
| GET | `/events/{slug}` | Detail event | ❌ |
| GET | `/events-search?q=` | Cari event | ❌ |

### Merchandise (Public)
| Method | Endpoint | Deskripsi | Auth |
|--------|----------|-----------|------|
| GET | `/merchandises` | Daftar semua merchandise | ❌ |
| GET | `/merchandises/{slug}` | Detail merchandise | ❌ |
| GET | `/merchandises-search?q=` | Cari merchandise | ❌ |

### User Actions (Protected)
| Method | Endpoint | Deskripsi | Auth |
|--------|----------|-----------|------|
| POST | `/checkout` | Proses checkout | ✅ |
| GET | `/my-transactions` | Riwayat transaksi user | ✅ |

### Admin Actions (Protected)
| Method | Endpoint | Deskripsi | Auth |
|--------|----------|-----------|------|
| POST | `/events` | Buat event baru | ✅ |
| PUT | `/events/{slug}` | Update event | ✅ |
| DELETE | `/events/{slug}` | Hapus event | ✅ |
| POST | `/merchandises` | Buat merchandise baru | ✅ |
| PUT | `/merchandises/{slug}` | Update merchandise | ✅ |
| DELETE | `/merchandises/{slug}` | Hapus merchandise | ✅ |
| GET | `/transactions` | Semua transaksi | ✅ |
| PATCH | `/transactions/{id}/status` | Update status transaksi | ✅ |
| GET | `/transactions-statistics` | Statistik transaksi | ✅ |
| POST | `/categories` | Buat kategori baru | ✅ |
| PUT | `/categories/{slug}` | Update kategori | ✅ |
| DELETE | `/categories/{slug}` | Hapus kategori | ✅ |

---

## 📊 Data Models

### User
```json
{
  "id": 1,
  "full_name": "John Doe",
  "email": "john@example.com",
  "role": "user | admin"
}
```

### Event
```json
{
  "id": 1,
  "nama": "KMTI Music Fest",
  "slug": "kmti-music-fest",
  "description": "Annual music festival...",
  "start_date": "2025-12-20T18:00:00Z",
  "end_date": "2025-12-20T23:00:00Z",
  "sale_start_date": "2025-12-01T00:00:00Z",
  "sale_end_date": "2025-12-19T23:59:59Z",
  "price": 150000,
  "location": "Campus Stadium",
  "image": "events/image.jpg",
  "category_id": 1,
  "category": { "category": "Music" }
}
```

### Merchandise
```json
{
  "id": 1,
  "nama": "KMTI Hoodie",
  "slug": "kmti-hoodie",
  "description": "Premium cotton...",
  "price": 175000,
  "available": true,
  "ukuran": ["S", "M", "L", "XL"],
  "image": "merchandises/hoodie.jpg"
}
```

### Transaction
```json
{
  "id": 1,
  "nama": "John Doe",
  "type": "event | merchandise",
  "status": "pending | success | failed",
  "details": {
    "user": { "name": "John Doe", "email": "..." },
    "event": { "name": "Music Fest", "price": 150000 },
    "order": { "quantity": 2 },
    "payment": { "total_amount": 300000 }
  },
  "created_at": "2025-12-05T10:00:00Z"
}
```

### Statistics (Admin)
```json
{
  "total_transactions": 100,
  "success_transactions": 80,
  "pending_transactions": 15,
  "failed_transactions": 5
}
```

---

## 🔐 Keamanan

### Authentication
- **JWT Token** - Token disimpan di DataStore Preferences
- **Auth Interceptor** - Otomatis menambahkan token ke header request
- **Role-based Access** - Redirect berdasarkan role (admin/user)

### API Security
- **Bearer Token** - Format: `Authorization: Bearer <token>`
- **Token Validation** - Validasi token di splash screen

---

## 🎨 Design System

### Color Palette
| Nama | Light Mode | Dark Mode | Fungsi |
|------|------------|-----------|--------|
| Primary | Deep Blue | Electric Blue | Warna utama |
| Secondary | Vibrant Orange | Gold | Aksen |
| Background | White | Deep Slate | Latar belakang |
| Surface | Light Gray | Dark Gray | Card & Container |

### Typography
- **Font Family**: Inter / Poppins (Google Fonts)
- **Scale**: Material 3 Typography Scale

### Theme Support
- ✅ Light Mode
- ✅ Dark Mode
- ✅ Dynamic Color (Android 12+)

---

## 📱 Screen Flow

### Authentication Flow
```
Splash Screen
    │
    ├── [Token Valid] ──► Check Role
    │                         │
    │                         ├── [Admin] ──► Admin Dashboard
    │                         │
    │                         └── [User] ──► User Home
    │
    └── [No Token] ──► Login Screen
                           │
                           ├── [Login Success] ──► Check Role...
                           │
                           └── [Register] ──► Register Screen
                                                  │
                                                  └── [Success] ──► Login Screen
```

### User Flow
```
User Home
    │
    ├── Events Tab ──► Events List ──► Event Detail ──► Checkout
    │
    ├── Merch Tab ──► Merch List ──► Merch Detail ──► Checkout
    │
    └── Profile Tab ──► My Transactions
                    └── Logout
```

### Admin Flow
```
Admin Dashboard
    │
    ├── Manage Events ──► Create/Edit/Delete Event
    │
    ├── Manage Merch ──► Create/Edit/Delete Merchandise
    │
    ├── Manage Categories ──► Create/Edit/Delete Category
    │
    ├── Manage Transactions ──► Transaction Detail ──► Update Status
    │
    └── Logout
```

---

## 🚀 Cara Menjalankan Aplikasi

### Prerequisites
1. Android Studio Ladybug (2024.2.1) atau lebih baru
2. JDK 11
3. Android SDK 36
4. Backend API server running

### Setup
1. Clone repository
2. Buka project di Android Studio
3. Sync Gradle
4. Konfigurasi base URL di `AppModule.kt`
5. Run aplikasi

### Build APK
```bash
./gradlew assembleDebug
```

---

## 📝 Catatan Pengembangan

### Known Issues
1. Register tidak mengembalikan token (perlu login manual setelah register)
2. Image upload menggunakan URL string (bukan multipart)

### Future Improvements
- [ ] Implementasi image upload dengan Multipart
- [ ] Push notification untuk update transaksi
- [ ] Offline mode dengan Room Database
- [ ] Payment gateway integration
- [ ] QR Code untuk tiket event

---

## 👨‍💻 Tim Pengembang

| Nama | NIM | Role |
|------|-----|------|
| [Nama Mahasiswa] | [NIM] | Mobile Developer |

---

## 📄 Lisensi

Proyek ini dibuat untuk keperluan tugas akhir mata kuliah **Pemrograman Aplikasi Mobile (PAM)** Semester 5.

---

*Dokumen ini dibuat pada: 5 Desember 2025*

