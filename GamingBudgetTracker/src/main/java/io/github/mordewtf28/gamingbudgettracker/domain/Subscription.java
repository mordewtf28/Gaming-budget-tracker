package io.github.mordewtf28.gamingbudgettracker.domain;

import io.github.mordewtf28.gamingbudgettracker.exception.BlankFieldException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;

public class Subscription extends Expense {

    private String name;
    private LocalDate cancellationDate;
    private SubscriptionType subscriptionType;

    public Subscription(String gameId, BigDecimal amount, LocalDate date,
            String name, SubscriptionType subscriptionType) {
        super(gameId, amount, date);
        if (name == null || name.isBlank()) {
            throw new BlankFieldException(name);
        }
        this.name = name;
        this.subscriptionType = subscriptionType;
        this.cancellationDate = null;
    }

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
        BigDecimal months = BigDecimal.valueOf(12);
        if (isActive(month)) {
            if (subscriptionType.equals(subscriptionType.ANNUAL)) {
                return getAmount().divide(months, 2, RoundingMode.HALF_UP);
            }else{
                return getAmount();
            }
        }
        return BigDecimal.ZERO;
    }

    public boolean isActive(YearMonth month) {
        YearMonth cancellationMonth = YearMonth.from(cancellationDate);
        if (cancellationDate == null) {
            return true;
        } else if (month.isBefore(cancellationMonth)
                || month.equals(cancellationMonth)) {
            return true;
        }
        return false;
    }
}
