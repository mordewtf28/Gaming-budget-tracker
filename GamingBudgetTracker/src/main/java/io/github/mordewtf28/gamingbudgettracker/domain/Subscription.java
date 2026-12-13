package io.github.mordewtf28.gamingbudgettracker.domain;

import io.github.mordewtf28.gamingbudgettracker.exception.BlankFieldException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class Subscription extends Expense {

    private String name;
    private LocalDate cancellationDate;
    private SubscriptionType subscriptionType;

    public Subscription(String gameId, BigDecimal amount, LocalDate date,
            String name, SubscriptionType subscriptionType) {
        super(gameId, amount, date);
        if(name == null || name.isBlank()){
            throw new BlankFieldException(name);
        }
        this.name = name;
        this.subscriptionType = subscriptionType;

    }

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
