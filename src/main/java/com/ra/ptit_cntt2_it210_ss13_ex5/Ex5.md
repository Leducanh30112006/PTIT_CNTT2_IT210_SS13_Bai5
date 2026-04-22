Phần 1 - Phân tích kịch bản lỗi
1. Kịch bản lỗi LazyInitializationException
   Nguyên nhân: Khi bạn cấu hình FetchType.LAZY cho danh sách chi tiết đơn thuốc, Hibernate sẽ không tải dữ liệu này ngay. Nếu bạn đóng Session (thường là sau khi kết thúc tầng DAO/Service) rồi sau đó mới gọi prescription.getDetails() ở tầng View (Thymeleaf), Hibernate sẽ không còn kết nối nào để truy vấn vào DB nữa và tung ra lỗi này.

Cách khắc phục:

Cách 1: Sử dụng JOIN FETCH trong câu truy vấn HQL để chủ động lấy dữ liệu ngay trong khi Session còn mở: FROM Prescription p JOIN FETCH p.details.

Cách 2: Sử dụng cấu hình OpenSessionInViewFilter trong web.xml hoặc cấu hình Spring để giữ Session mở cho đến khi View được render xong.

Cách 3: Gọi Hibernate.initialize(prescription.getDetails()) trước khi đóng Session.