# Lab 02 – Hello World across Mobile Frameworks

- **Họ tên:** Lê Nguyễn Thảo Anh
- **MSSV:** 24090028

Cùng một ứng dụng bộ đếm (Hello World, họ tên, MSSV, nút −, Reset, +) viết bằng 3 framework, chạy trên máy ảo Android.

| Thư mục | Framework | File chính |
|---|---|---|
| `compose_counter/` | Jetpack Compose (Kotlin) | `app/src/main/java/.../MainActivity.kt` |
| `flutter_counter/` | Flutter (Dart) | `lib/main.dart` |
| `rn_counter/` | React Native + Expo (TypeScript) | `App.tsx` |

Thử thách tự chọn đã làm: ngăn giá trị âm (nút − bị vô hiệu khi bằng 0), nhấn giữ vào số để reset, đổi màu số (0 đen, >0 xanh).

### Kết quả chạy trên máy ảo

<table>
  <tr>
    <th>Jetpack Compose</th>
    <th>Flutter</th>
    <th>React Native (Expo)</th>
  </tr>
  <tr>
    <td><img width="250" alt="Jetpack Compose (Kotlin)" src="https://github.com/user-attachments/assets/2bc87e92-8ddb-4573-8c79-650c4ad6943d" /></td>
    <td><img width="250" alt="flutter_counter" src="https://github.com/user-attachments/assets/6168f9e9-04e3-4750-a65e-4fc4fbfb8bc9" /></td>
    <td><img width="250" alt="rn_counter" src="https://github.com/user-attachments/assets/e0a5f7a9-2c22-46e0-b144-e7f17f96d2b7" /></td>
  </tr>
</table>

## 1. Cài đặt môi trường

Máy: Windows __ , RAM __ GB. Máy ảo: Pixel __ , API __.

### Jetpack Compose
- Android Studio __ (dùng lại từ Lab 01), Android SDK API __.
- Tạo project: New Project → Empty Activity (Kotlin DSL).

<table>
  <tr>
    <td align="center"><img width="400" alt="android_version" src="https://github.com/user-attachments/assets/6da99476-e158-4e3a-ab6e-c94bb1354d87" /><br/>Phiên bản Android Studio</td>
    <td align="center"><img width="400" alt="device_manager" src="https://github.com/user-attachments/assets/71247b5b-32df-41ca-a609-33a11f0aee67" /><br/>Máy ảo trong Device Manager</td>
  </tr>
  <tr>
    <td align="center"><img width="400" alt="SDK_platform" src="https://github.com/user-attachments/assets/370adb4c-3d60-470c-97e3-b3dd4ce72ff4" /><br/>SDK Platforms</td>
    <td align="center"><img width="400" alt="SDK_tools" src="https://github.com/user-attachments/assets/e200625d-4dac-4b72-8178-fac386d66775" /><br/>SDK Tools</td>
  </tr>
</table>

### Flutter
- Flutter __ / Dart __, cài qua __ (VS Code / zip), thêm `flutter\bin` vào PATH.
- Extension VS Code: Flutter, Dart.
- Tạo project: `flutter create flutter_counter`, chạy: `flutter run`.

<table>
  <tr>
    <td align="center"><img width="400" alt="flutter_version" src="https://github.com/user-attachments/assets/e8f0f0b7-9e73-42d3-8f1e-91eadc1ab6e5" /><br/><code>flutter --version</code></td>
    <td align="center"><img width="400" alt="flutter_device" src="https://github.com/user-attachments/assets/a656a8ca-ea38-442d-966b-ea8336dbd718" /><br/><code>flutter devices</code></td>
  </tr>
  <tr>
    <td align="center"><img width="400" alt="flutter_doctor" src="https://github.com/user-attachments/assets/3c2f4535-a1c2-4548-b66b-0c4a26329cb1" /><br/><code>flutter doctor</code> trước khi sửa lỗi</td>
    <td align="center"><img width="400" alt="flutter_doctor_after" src="https://github.com/user-attachments/assets/f5e3584b-4cc5-43aa-9f94-95d6e8711a89" /><br/><code>flutter doctor</code> sau khi sửa lỗi</td>
  </tr>
</table>

### React Native (Expo)
- Node.js __ LTS, npm __, VS Code.
- Tạo project: `npx create-expo-app@latest rn_counter --template blank-typescript`, chạy: `npx expo start` → `a` (Expo Go).

<table>
  <tr>
    <td align="center"><img width="400" alt="node_version" src="https://github.com/user-attachments/assets/50684634-9642-4b7b-9b02-ef85f417faf4" /><br/>Phiên bản Node.js / npm</td>
    <td align="center"><img width="400" alt="node_doctor" src="https://github.com/user-attachments/assets/fa31625e-d534-4383-ba3d-513c3efd5f85" /><br/>Kiểm tra môi trường</td>
  </tr>
  <tr>
    <td align="center" colspan="2"><img width="400" alt="node_qr_app" src="https://github.com/user-attachments/assets/359311a9-469b-4900-8a53-027de2a932a6" /><br/><code>npx expo start</code> (mã QR, mở Expo Go)</td>
  </tr>
</table>

## 2. Lỗi gặp phải và cách khắc phục

| Framework | Lỗi | Nguyên nhân | Cách khắc phục |
|---|---|---|---|
| Flutter | `flutter : The term 'flutter' is not recognized` | Đã có Flutter SDK ở `E:\dev\flutter` nhưng chưa thêm vào PATH | Thêm `E:\dev\flutter\bin` vào biến môi trường Path (User), đóng và mở lại PowerShell/VS Code |
| Flutter | `cmdline-tools component is missing` / `Android sdkmanager not found` | Android SDK chuyển sang ổ E (`E:\Android_project\android_SDK`) và chưa cài Command-line Tools | Android Studio → SDK Manager → SDK Tools → cài **Android SDK Command-line Tools (latest)**; rồi `flutter config --android-sdk "E:\Android_project\android_SDK"` |
| Flutter | `Android license status unknown` / `Some Android licenses not accepted` | Chưa chấp nhận license của Android SDK | Chạy `flutter doctor --android-licenses`, gõ `y` để chấp nhận tất cả (bản Flutter mới báo "option is no longer needed" thì bỏ qua), sau đó chạy lại `flutter doctor -v` |
| Flutter | `flutter run` thất bại: `Android sdkmanager did not install NDK 28.2.13676358 into E:\Android_project\android_SDK` / `Package ndk not found` / `BUILD FAILED` | Gradle cần NDK nhưng tự động cài không được (SDK nằm ở ổ E, `sdkmanager` đã lỗi thời) | Android Studio → SDK Manager → SDK Tools → tick **Show Package Details** → **NDK (Side by side)** → chọn đúng **28.2.13676358** → Apply; sau đó chạy lại `flutter run` |


## 3. So sánh framework

> Đây là bản điền sẵn theo trải nghiệm phổ biến, hãy chỉnh lại cột "Độ khó cài đặt" và "Trải nghiệm" cho đúng với bạn.

| Tiêu chí | Android Java | Compose | Flutter | React Native |
|---|---|---|---|---|
| Ngôn ngữ | Java | Kotlin | Dart | JavaScript / TypeScript |
| Công cụ | Android Studio, Android SDK, Gradle | Android Studio, Android SDK, Gradle | Flutter SDK, VS Code / Android Studio, Android SDK | Node.js, npm, VS Code, Expo CLI, Expo Go |
| Độ khó cài đặt | Trung bình (cài Android Studio + SDK) | Dễ (dùng lại từ Lab 01) | Khó nhất (PATH, `flutter doctor`, license, cmdline-tools) | Dễ đến trung bình (Node + Expo Go, không cần build native) |
| Cấu trúc dự án | `java/` + `res/layout/*.xml` tách logic và giao diện | Chỉ file `.kt`, không có XML layout | `lib/main.dart` + `pubspec.yaml` + thư mục native `android/`, `ios/`... | `App.tsx` + `package.json` + `app.json` + `node_modules/` |
| Thành phần UI | View XML: `TextView`, `Button`, `FloatingActionButton` | Hàm `@Composable`: `Text`, `Button`, `Column`, `Row` | Widget: `Text`, `ElevatedButton`, `Column`, `Row` | Component JSX: `View`, `Text`, `Pressable` |
| Xử lý sự kiện | `setOnClickListener` (anonymous class, lambda, implements) | Tham số `onClick = { }` | Tham số `onPressed: ...` | Prop `onPress={() => ...}` |
| Quản lý trạng thái | Biến thường + tự gọi `setText()` để cập nhật UI | `remember { mutableStateOf() }`, UI tự vẽ lại | `StatefulWidget` + `setState()` | Hook `useState()` + `setCount()` |
| Hot Reload / Fast Refresh | Không (Apply Changes hạn chế, phải build lại) | Live Edit / Preview, hạn chế | Hot Reload rất nhanh, giữ state | Fast Refresh rất nhanh, giữ state |
| Nền tảng hỗ trợ | Android | Android (Compose Multiplatform cho iOS/desktop) | Android, iOS, Web, Windows, macOS, Linux | Android, iOS (Web qua Expo) |
| Trải nghiệm | Code dài, nhiều XML | Gọn, hiện đại, build Gradle hơi chậm | Hot Reload sướng nhất, cài đặt mất thời gian nhất | Dễ bắt đầu nếu biết JS, chạy ngay bằng Expo Go |

**Dễ cài đặt nhất:** __ . **Dễ lập trình nhất:** __ .

**Lựa chọn cho đồ án cuối kỳ:** __ , vì __ .

## 4. Video demo

Link: __
