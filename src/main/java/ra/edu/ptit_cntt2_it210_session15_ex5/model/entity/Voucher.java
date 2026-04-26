package ra.edu.ptit_cntt2_it210_session15_ex5.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "vouchers")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String code;

    private Integer usageLimit;
    private Integer usedCount;

    private LocalDateTime expiryDate;
    private String status;
}

