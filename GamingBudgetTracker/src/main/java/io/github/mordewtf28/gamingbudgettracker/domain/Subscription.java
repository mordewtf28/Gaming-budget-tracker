package io.github.mordewtf28.gamingbudgettracker.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class Subscription extends Expense {

    private LocalDate cancellationDate;
    private SubscriptionType subscriptionType;

    public Subscription(String gameId, BigDecimal amount, LocalDate date,
             SubscriptionType suscriptionType) {
        super(gameId, amount, date);
        this.subscriptionType = suscriptionType;

    }

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

}
