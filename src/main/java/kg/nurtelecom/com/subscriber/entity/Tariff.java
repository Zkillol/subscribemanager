package kg.nurtelecom.com.subscriber.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tariffs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tariff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "monthly_fee", nullable = false, precision = 19, scale = 2)
    private BigDecimal monthlyFee;

    @Column(name = "internet_gb", nullable = false)
    private Integer internetGb;

    @Column(name = "minutes", nullable = false)
    private Integer minutes;

    @Column(name = "sms_count", nullable = false)
    private Integer smsCount;

    @OneToMany(mappedBy = "tariff")
    @Builder.Default
    private List<Subscriber> subscribers = new ArrayList<>();
}