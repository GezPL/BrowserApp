# 🌐 Mini Browser Tool

> Một ứng dụng JavaFX mô phỏng trình duyệt mini, hỗ trợ gửi HTTP request (GET, POST, HEAD), hiển thị kết quả, và tải trang web trực tiếp như Chrome.

---

## 🚀 Tổng quan
**Mini Browser Tool** là một project JavaFX kết hợp giữa trình duyệt và công cụ kiểm tra HTTP.  
Ứng dụng cho phép bạn gửi các request tùy chỉnh, xem phản hồi chi tiết và hiển thị nội dung web trực tiếp trên giao diện.

---

## 🧭 Tính năng chính

### 🔹 1. Giao diện trực quan
- ComboBox chọn **phương thức HTTP**: `GET`, `POST`, `HEAD`
- Ô nhập **URL**
- Vùng nhập **Request Body** (chỉ dùng cho POST)
- Nút **“Send”** để gửi request
- Hai tab hiển thị kết quả:
  - 🧾 **Response** → hiển thị header, status, và nội dung phản hồi
  - 🌍 **Web View** → hiển thị trang web trực tiếp như trình duyệt thật

---

### 🔹 2. Hỗ trợ đầy đủ HTTP Request
- **GET:** tải và hiển thị nội dung trang
- **POST:** gửi dữ liệu dạng JSON hoặc form-data
- **HEAD:** chỉ lấy thông tin header
- Tự động thêm `https://` nếu người dùng nhập thiếu
- Bắt lỗi mạng, lỗi URL, lỗi request không hợp lệ và hiển thị rõ ràng

---

### 🔹 3. Hiển thị kết quả thông minh
- Tự động phân biệt **HTML**, **JSON**, **text**
- Tab Response hiển thị nội dung dạng text
- Tab Web View render HTML trực tiếp (sử dụng `WebEngine`)
- Cho phép **tải và lưu nội dung trang** giống trình duyệt Chrome (`Save As`)

---

### 🔹 4. Chức năng tải trang
- Sau khi tải thành công, ứng dụng tự động lưu file `.html` về máy
- Tên file tự động đặt theo domain hoặc timestamp
- Có thể mở xem offline sau khi tải

---

### 🔹 5. Cấu trúc dự án
src/
└── application/
├── BrowserController.java
├── BrowserView.fxml
└── Main.java

yaml
Sao chép mã

---

### 🔹 6. Điểm cộng kỹ thuật
✅ Giao diện tách biệt FXML  
✅ Đa luồng: không bị đơ khi tải web lớn  
✅ Dễ mở rộng (thêm PUT, DELETE, cookie, history...)  
✅ Format kết quả rõ ràng, thân thiện cho dev

---

## 🛠️ Cách chạy project

### Yêu cầu
- Java 17 trở lên  
- JavaFX SDK (thường tích hợp sẵn trong IDE như Eclipse, IntelliJ)  

### Cách chạy
1. Mở project trong IDE
2. Chạy file `Main.java`
3. Giao diện ứng dụng sẽ hiện ra — nhập URL và nhấn **Send** 🚀

---

## 🧩 Định hướng phát triển thêm
- Lưu **lịch sử truy cập**
- Thêm **Download Manager**
- Cho phép chọn thư mục lưu file tải về
- Hỗ trợ thêm phương thức PUT, DELETE
- Hiển thị **Content-Type**, **Response Time**, **Cookies**

---

## 👨‍💻 Tác giả
**Long đại ka**  
📚 Sinh viên ngành Công nghệ Thông tin  
💡 Mục tiêu: học lập trình thật chắc, code app xịn, giao diện đẹp, hiệu năng cao

---

## 🖼️ Ảnh minh họa (gợi ý)
> *Có thể thêm sau khi bạn chụp màn hình app chạy thành công:*
Giao diện chính

Gửi POST request

Web View hiển thị website

File HTML được tải về

yaml
Sao chép mã

---

⭐ **Nếu bạn thích project này, hãy thả 1 sao trên GitHub nha!**
