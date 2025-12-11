package br.ufrn.balance.repositories;

import br.ufrn.balance.shared.models.Balance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BalanceRepository extends JpaRepository<Balance, String> {

    Balance getBalanceById(String id);
}
