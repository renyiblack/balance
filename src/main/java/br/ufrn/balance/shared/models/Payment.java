package br.ufrn.balance.shared.models;

import br.ufrn.balance.shared.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    PaymentStatus status;
    @Id
    private String id;
    private String fileName;
    private String name;
    @Column(name = "PAYMENT_VALUE", nullable = false)
    private String value;

    @Override
    public String toString() {
        return "Payment{" +
                "id='" + id + '\'' +
                ", fileName='" + fileName + '\'' +
                ", name='" + name + '\'' +
                ", value='" + value + '\'' +
                ", status=" + status +
                '}';
    }
}
