package br.ufrn.balance.shared.models;

import lombok.*;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Balance {
    @Id
    private String id;
    private String fileName;
    @Column(name = "BALANCE", nullable = false)
    private int balance;
}
