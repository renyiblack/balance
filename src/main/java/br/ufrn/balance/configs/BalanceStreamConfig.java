package br.ufrn.balance.configs;

import br.ufrn.balance.services.BalanceService;
import br.ufrn.balance.shared.models.File;
import br.ufrn.balance.shared.models.Payment;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;

import java.util.function.Function;

@Configuration
public class BalanceStreamConfig {

    private final BalanceService balanceService;

    public BalanceStreamConfig(BalanceService balanceService) {
        this.balanceService = balanceService;
    }

    @Bean
    public Function<Flux<File>, Flux<Payment>> processBalance() {
        return flux -> flux.flatMap(balanceService::pay);
    }
}
