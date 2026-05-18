POST và PUT đều dùng để gửi dữ liệu lên server nhưng mục đích sử dụng khác nhau.

POST dùng để tạo mới tài nguyên.
PUT thường dùng để cập nhật hoặc thay thế tài nguyên đã tồn tại.

Về tính idempotent:

PUT là idempotent, nghĩa là gửi nhiều lần cùng một request thì kết quả trên server vẫn như nhau.
POST không idempotent, vì mỗi lần gửi có thể tạo ra một tài nguyên mới.

Trong bài này, client gửi thông tin để tạo đơn hàng mới và hệ thống tự sinh orderId, vì vậy phải sử dụng POST /api/v1/orders.

Do đó đồng nghiệp B đúng vì POST phù hợp với chức năng tạo mới tài nguyên.