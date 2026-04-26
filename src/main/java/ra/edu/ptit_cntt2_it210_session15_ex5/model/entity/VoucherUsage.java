package ra.edu.ptit_cntt2_it210_session15_ex5.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "voucher_usage", uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "voucher_id"})})
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VoucherUsage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @ManyToOne
    @JoinColumn(name = "voucher_id")
    private Voucher voucher;

    private LocalDateTime usedAt;
}
