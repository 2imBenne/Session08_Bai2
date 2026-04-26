# Phần 1: Phân tích lỗi 400 Bad Request - MethodArgumentNotValidException

## Bối cảnh lỗi
Khi HR nhập tuổi là 16 (không thỏa mãn điều kiện từ 18-60) và bấm Submit, hệ thống báo lỗi 400 Bad Request kèm trang trắng thay vì hiển thị lại form với dòng chữ đỏ cảnh báo.

## Nguyên nhân
Trong Spring MVC, khi sử dụng `@Valid` để kiểm tra tính hợp lệ của dữ liệu đầu vào (data binding/validation) cho một đối tượng (ở đây là `@ModelAttribute EmployeeDto`), kết quả của quá trình kiểm tra này sẽ được lưu trữ trong đối tượng `BindingResult`.

Tuy nhiên, có một **quy tắc bắt buộc** của Spring Framework đối với `BindingResult`: 
Tham số `BindingResult` phải được đặt **ngay sát phía sau** tham số của đối tượng mà nó cần validate.

Trong mã nguồn hiện tại của dự án:
```java
public String saveEmployee(
        @Valid @ModelAttribute("employee") EmployeeDto employee,
        Model model,
        BindingResult bindingResult) { ... }
```
Tham số `Model model` đã vô tình bị đặt xen vào giữa `EmployeeDto` và `BindingResult`.

Do đó, khi Spring thực hiện quá trình validate và phát hiện tuổi 16 là không hợp lệ, nó không tìm thấy đối tượng `BindingResult` ngay phía sau `EmployeeDto` để ghi nhận lỗi vào đó. Kết quả là cơ chế xử lý lỗi tự động của Spring được kích hoạt, ném thẳng ra ngoại lệ `MethodArgumentNotValidException` (hoặc `BindException`) và đẩy mã lỗi HTTP 400 Bad Request ra ngoài trình duyệt, tạo thành trang trắng bóc mà HR đang gặp phải. Các dòng lệnh kiểm tra `if (bindingResult.hasErrors())` ở bên trong hoàn toàn không có cơ hội được thực thi.
