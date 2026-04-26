1. Thiết kế Cơ sở dữ liệu (ERD)
Vouchers: Lưu thông tin mã, số lượng giới hạn (usage_limit), số lượng đã dùng (used_count) và thời hạn.
Users: Thông tin người dùng.
Voucher_Usage: Bảng trung gian lưu lịch sử userId đã dùng voucherId nào. Đây là chốt chặn để một người không dùng mã 2 lần.

2. Chiến lược xử lý Concurrency (Concurrency Control)
Tại sao lỗi xảy ra?
Khi 2 luồng (Thread) cùng đọc số lượng mã còn lại là 1, cả hai đều thấy "thỏa mãn điều kiện" nên cùng thực hiện lệnh Update lên thành 2. Đây gọi là Race Condition.
Giải pháp đề xuất: Pessimistic Locking (Khóa bi quan)
Trong trường hợp "Flash Sale Giờ Vàng", tỉ lệ tranh chấp là cực cao (hàng nghìn người tranh 10 mã).

Lựa chọn: Sử dụng @Lock(LockModeType.PESSIMISTIC_WRITE).

Lý do: Khi một người vừa chạm vào bản ghi Voucher đó, Database sẽ "khóa" bản ghi này lại ngay lập tức. Những người khác đến sau phải xếp hàng đợi cho đến khi người đầu tiên hoàn tất giao dịch. Điều này đảm bảo tính chính xác tuyệt đối, không có hiện tượng "vượt rào".