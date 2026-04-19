PHẦN 1: GỠ MÌN TƯ DUY
Cấu hình LocaleResolver: * Chọn: CookieLocaleResolver.

Lý do: Yêu cầu là "ngày mai mở lại vẫn là Tiếng Anh". Session sẽ chết khi đóng trình duyệt, còn Cookie có thể lưu trữ dữ liệu xuống ổ cứng khách hàng với thời hạn dài (ví dụ 30 ngày), đảm bảo cài đặt ngôn ngữ được duy trì qua nhiều phiên làm việc.

Giải quyết Bẫy 1 (Lỗi 400):

Tại sao lỗi? Theo mặc định, @CookieValue coi việc tồn tại Cookie đó là bắt buộc (required=true). Nếu khách lạ truy cập lần đầu, trình duyệt chưa có Cookie, Spring sẽ không tìm thấy và ném lỗi 400 ngay lập tức.

Cách cứu: Thêm thuộc tính defaultValue vào Annotation.

Ví dụ: @CookieValue(value = "lang", defaultValue = "vi"). Lúc này nếu không có Cookie, nó sẽ tự lấy giá trị "vi" thay vì nổ lỗi.