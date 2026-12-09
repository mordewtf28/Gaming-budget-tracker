package io.github.mordewtf28.gamingbudgettracker.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class Subscription extends Expense {

    private LocalDate startDate;
    private LocalDate cancellationDate;
    private SubscriptionType subscriptionType;

    public Subscription(String gameId, BigDecimal amount, LocalDate date,
            LocalDate startDate, LocalDate cancellationDate,
            SubscriptionType suscriptionType) {
        super(gameId, amount, date);
        this.startDate = startDate;
        this.cancellationDate = cancellationDate;
        this.subscriptionType = suscriptionType;

    }

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
