package ra.edu.ptit_cntt2_it210_session15_ex5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it210_session15_ex5.model.entity.VoucherUsage;

@Repository
public interface VoucherUsageRepository extends JpaRepository<VoucherUsage, Long> {
    boolean existsByUserIdAndVoucherId(Long userId, Long voucherId);
}
