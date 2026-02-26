# PickImage 📸
A simple Android app built to learn and implement **Image Storage** in Android covering Internal Storage, External Storage, and Gallery (MediaStore) with **MVVM architecture.**

---

## 📚 Purpose
This project was built as a learning exercise to understand how image storage works in Android — from picking images via gallery/camera to saving them in different storage locations.

---

## 🏗️ Architecture
This project follows the **MVVM (Model-View-ViewModel)** pattern with a **Repository** layer.

```
UI (ImageScreen)
      ↓
 ImageViewModel
      ↓
 ImageRepository
      ↓
   FileUtils
```

---

## 📁 Project Structure

```
com.example.pick_image
│
├── data
│   └── repository          → ImageRepository.kt
│
├── ui
│   └── image               → ImageViewModel.kt
│                           → ImageViewModelFactory.kt
│                           → ImageScreen.kt
│
├── utils                   → FileUtils.kt
│
└── MainActivity.kt
```

---

## 🗄️ Storage Concepts Covered

| Concept | Description |
|---|---|
| Internal Storage | Private storage, deleted on uninstall |
| External Storage | App's own folder on shared storage |
| Gallery (MediaStore) | Saves image visible in gallery app |
| FileProvider | Securely shares file URI with camera app |
| ContentResolver | Bridge between app and Android content system |
| Bitmap | Converts URI to actual image data for saving |

---

## 🚀 Features
- Pick image from **Gallery**
- Capture image from **Camera**
- Save image to **Internal Storage**
- Save image to **External Storage**
- Save image to **Gallery** using MediaStore
- Display **saved file path** in UI
- **Image preview** after picking/capturing
- Runtime **camera permission** handling

---

## 📷 How Image Storage Works

### Gallery Pick Flow:
```
User picks image from gallery
        ↓
Android returns URI
(just an address/pointer to image)
        ↓
URI → Bitmap (actual image data)
        ↓
Bitmap saved to chosen storage location
        ↓
File path displayed in UI
```

### Camera Capture Flow:
```
User clicks camera button
        ↓
Permission check via RequestPermission
        ↓
Empty file created in chosen storage
        ↓
FileProvider converts file path to secure URI
        ↓
URI passed to camera app
        ↓
Camera saves photo to that URI
        ↓
Image displayed from same URI
```

---

## 🔐 FileProvider

FileProvider acts as a secure middleman between our app and the camera app. Android does not allow sharing raw file paths between apps (security restriction since Android 7.0). FileProvider converts raw file paths into secure content URIs.

```
Raw file path (NOT shareable)
/data/data/com.example.pick_image/files/images/photo.jpg
        ↓ FileProvider
Secure content URI (shareable)
content://com.example.pick_image.fileprovider/internal_images/photo.jpg
```

---

## 💾 Storage Options Comparison

| Storage | Location | Visible in Gallery | Deleted on Uninstall | Permission Needed |
|---|---|---|---|---|
| Internal | `/data/data/app/files/` | ❌ | ✅ | ❌ |
| External | `/sdcard/Android/data/app/` | ❌ | ✅ | ❌ |
| Gallery | `/sdcard/Pictures/` | ✅ | ❌ | ❌ (Android 10+) |

---

## 🔄 Why Bitmap?

When picking from gallery, Android gives a URI — just an address, not actual image data. To save a copy we need to:
1. Convert URI → Bitmap (actual image data in memory)
2. Write Bitmap → save to desired storage location

> **Note:** In real world apps you would use the URI directly to display or upload without saving a copy. We save a copy here purely for learning purposes.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Programming language |
| Jetpack Compose | UI |
| ViewModel | UI state management |
| StateFlow | Reactive state |
| ActivityResultContracts | Gallery picker, Camera, Permissions |
| FileProvider | Secure file sharing with camera |
| MediaStore | Saving image to gallery |
| Coil | Async image loading and display |
| ContentResolver | Reading image data from URI |
| BitmapFactory | Converting raw bytes to Bitmap |

---

## 📦 Dependencies

```kotlin
// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")

// Coil - image loading
implementation("io.coil-kt:coil-compose:2.6.0")
```

---

## 📋 Permissions

```xml
<!-- Camera permission -->
<uses-permission android:name="android.permission.CAMERA" />

<!-- Storage permissions for older Android versions -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"
    android:maxSdkVersion="32" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE"
    android:maxSdkVersion="29" />
```

---

## 🧠 Key Learnings
- Internal storage is private — no other app can access it
- External storage is shared — but app's own folder is still semi-private
- Gallery storage uses MediaStore — image becomes visible in gallery app
- FileProvider is mandatory for sharing files with other apps like camera
- `ActivityResultContracts` is the modern way to handle gallery, camera and permissions
- Coil makes image loading from URI simple and efficient
- Always request runtime permissions before accessing camera
- `content://` URIs are safer than raw file paths for inter-app communication
