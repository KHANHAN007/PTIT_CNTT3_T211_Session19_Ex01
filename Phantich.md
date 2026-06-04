Trong đoạn code ban đầu:

private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);

Dòng này nghĩa là:

30 giây → đổi sang mili giây

Tức là:

30 giây = 30.000 ms

Khi tạo token:

Date expiryDate = new Date(now.getTime() + ACCESS_TOKEN_EXPIRATION_MS);

Token sẽ hết hạn sau đúng 30 giây kể từ thời điểm tạo.

Trong khi yêu cầu nghiệp vụ là Access Token phải sống 15 phút, tức là:

15 phút = 900 giây = 900.000 ms

Vì vậy nguyên nhân người dùng phải đăng nhập lại liên tục là do thời gian hết hạn token đang bị cấu hình quá ngắn, chỉ
30 giây thay vì 15 phút.