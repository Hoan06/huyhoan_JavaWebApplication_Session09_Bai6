Phần 1: Gỡ mìn tư duy
Lựa chọn Resolver: Sử dụng CookieLocaleResolver.

Lý do: SessionLocaleResolver chỉ lưu thông tin trong bộ nhớ tạm của trình duyệt, sẽ bị xóa sạch ngay khi khách đóng tab hoặc tắt máy ngủ. Chỉ có CookieLocaleResolver mới ghi dữ liệu xuống ổ cứng của khách hàng, cho phép hệ thống "nhận ra" ngôn ngữ ưa thích của họ vào ngày hôm sau.

Xử lý lỗi 400 (Bẫy 1):

Nguyên nhân: Lỗi xảy ra vì mặc định @CookieValue có thuộc tính required = true. Khi khách lạ truy cập, trình duyệt không có Cookie đó gửi lên, dẫn đến Spring ném ngoại lệ MissingRequestCookieException.

Giải pháp: Thêm thuộc tính defaultValue (ví dụ: defaultValue = "light") vào @CookieValue. Thuộc tính này sẽ tự động đặt required = false và gán một giá trị mặc định nếu Cookie không tồn tại, giúp thoát lỗi 400.