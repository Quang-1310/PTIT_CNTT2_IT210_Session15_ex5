package ra.edu.ptit_cntt2_it210_session15_ex5.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.ptit_cntt2_it210_session15_ex5.model.entity.Voucher;
import ra.edu.ptit_cntt2_it210_session15_ex5.model.entity.VoucherUsage;
import ra.edu.ptit_cntt2_it210_session15_ex5.repository.VoucherRepository;
import ra.edu.ptit_cntt2_it210_session15_ex5.repository.VoucherUsageRepository;

import java.time.LocalDateTime;

@Service
public class VoucherService {
    @Autowired
    private VoucherRepository voucherRepository;
    @Autowired
    private VoucherUsageRepository usageRepository;

    @Transactional
    public void applyVoucher(String code, Long userId) {
        Voucher voucher = voucherRepository.findByCodeForUpdate(code)
                .orElseThrow(() -> new RuntimeException("Mã giảm giá không tồn tại!"));

        if (!"ACTIVE".equals(voucher.getStatus()) || voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Mã giảm giá đã hết hạn hoặc không còn hiệu lực!");
        }

        if (voucher.getUsedCount() >= voucher.getUsageLimit()) {
            throw new RuntimeException("Mã giảm giá đã hết lượt sử dụng!");
        }

        if (usageRepository.existsByUserIdAndVoucherId(userId, voucher.getId())) {
            throw new RuntimeException("Bạn đã sử dụng mã này rồi!");
        }

        voucher.setUsedCount(voucher.getUsedCount() + 1);
        voucherRepository.save(voucher);

        VoucherUsage usage = new VoucherUsage();
        usage.setUserId(userId);
        usage.setVoucher(voucher);
        usage.setUsedAt(LocalDateTime.now());
        usageRepository.save(usage);
    }
}
