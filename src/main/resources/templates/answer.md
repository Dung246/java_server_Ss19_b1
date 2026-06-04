Trong lớp TokenService: private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);

Giá trị trên chỉ cho phép Access Token tồn tại 30 giây.
Khi người dùng gửi request sau 30 giây, phương thức: validateToken(token) sẽ phát hiện token đã
hết hạn và trả về false, khiến người dùng phải đăng nhập lại.

Yêu cầu nghiệp vụ quy định Access Token phải có thời hạn 15 phút, nhưng code lại cấu hình 30 
giây,dẫn đến trải nghiệm sử dụng bị gián đoạn.