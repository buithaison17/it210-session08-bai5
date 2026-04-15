# 1. Thiết kế Kiến trúc & Logic Validation (Spring MVC + Thymeleaf)

## 1.1 Phân loại Annotation theo quy tắc nghiệp vụ

### A. Annotation chuẩn (Bean Validation)
- @NotBlank: mã tour, tên tour
- @Size: giới hạn độ dài chuỗi
- @Pattern: định dạng TOUR-XXXX
- @Min / @Max: giới hạn giá tiền
- @Positive: giá tiền > 0
- @Future: ngày khởi hành trong tương lai
- @NotNull: field bắt buộc

---

### B. Custom Field-level Annotation
- @ValidTourCode  
  → kiểm tra prefix TOUR-, format nâng cao

- @ValidPriceStep  
  → giá tiền phải chia hết cho 1000

---

### C. Custom Class-level Annotation
- @ValidTourDateRange  
  → ngày kết thúc > ngày bắt đầu  
  → giới hạn thời gian tour ≤ 30 ngày  
  → kiểm tra logic giữa nhiều field

---

## 1.2 Flow xử lý dữ liệu

User nhập form (create-tour.html)  
→ Submit POST /tour/create  
→ TourController nhận @ModelAttribute TourDto  
→ Spring Validation Engine chạy:
- Bean Validation
- Custom Field Validator
- Custom Class-level Validator  
  → Nếu lỗi: BindingResult chứa errors  
  → Trả về Thymeleaf view + hiển thị th:errors  
  → Nếu hợp lệ: gọi Service → lưu DB

---

# 3. Kịch bản Test Rủi ro (Security & Robustness)

## Test Case 1: SQL Injection giả lập
Input:
- maTour = `TOUR-001' OR '1'='1`
- giaTien = 100000

Chống chịu:
- @Pattern + @ValidTourCode chặn format sai ngay từ đầu
- Input không xuống Repository
- Không tạo SQL → không injection

---

## Test Case 2: XSS Injection
Input:
- maTour = `<script>alert(1)</script>`
- tenTour = `<img src=x onerror=alert(1)>`

Chống chịu:
- @Pattern loại bỏ ký tự không hợp lệ
- Thymeleaf auto-escape output
- Không render HTML nguy hiểm

---

## Test Case 3: Giá trị âm / overflow
Input:
- giaTien = -999999999
- giaTien = 999999999999999999

Chống chịu:
- @Positive chặn số âm
- @Min / @Max chặn vượt giới hạn
- Tránh lỗi parse / DB overflow

---

## Test Case 4: Logic ngày sai
Input:
- ngayKhoiHanh = 2020-01-01

Chống chịu:
- @Future chặn ngày quá khứ
- @ValidTourDateRange kiểm tra logic toàn bộ form
- Không xuống Service layer

---

## Cơ chế chống lỗi 500 Server Error

- Validation chạy trước Service layer
- BindingResult giữ lỗi thay vì throw exception
- Controller luôn trả về view an toàn
- Không gọi DB khi dữ liệu invalid
- Thymeleaf auto-escape output

=> Kết luận: toàn bộ lỗi runtime được chuyển thành validation errors có kiểm soát, hệ thống không crash 500