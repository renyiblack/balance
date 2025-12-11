package br.ufrn.balance.services;

import br.ufrn.balance.repositories.BalanceRepository;
import br.ufrn.balance.shared.PaymentStatus;
import br.ufrn.balance.shared.models.Balance;
import br.ufrn.balance.shared.models.File;
import br.ufrn.balance.shared.models.Payment;
import lombok.extern.log4j.Log4j2;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;


@Service
@Log4j2
public class BalanceService {
    private final BalanceRepository balanceRepository;

    public BalanceService(BalanceRepository balanceRepository) {
        this.balanceRepository = balanceRepository;
    }

    public Mono<Payment> pay(File file) {
        Payment payment = file.getBody().stream().filter(p-> Objects.equals(p.getId(), file.getCurrentPaymentId())).findFirst().orElse(null);
        log.info("payment={}", payment);

        return Mono.fromCallable(() -> {
                    if(file.getCurrentBalance() == null){
                        file.setCurrentBalance(new Balance(UUID.randomUUID().toString(), file.getName(), 0));
                    }
                    Balance balance = balanceRepository.findById(file.getCurrentBalance().getId()).orElse(new Balance(UUID.randomUUID().toString(), file.getName(), 0));

                    if(payment.getStatus().equals(PaymentStatus.PAID)) {
                    balance.setBalance(balance.getBalance() + Integer.parseInt(payment.getValue()));
                    }
                    else{
                        balance.setBalance(balance.getBalance() - Integer.parseInt(payment.getValue()));
                    }
                    balanceRepository.save(balance);
                    return  payment;
                });
    }
}
