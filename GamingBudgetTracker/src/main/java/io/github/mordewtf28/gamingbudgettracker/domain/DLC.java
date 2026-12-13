package io.github.mordewtf28.gamingbudgettracker.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class DLC extends Expense {

    private ContentType contentType;
    private String name;

    public DLC(String gameId, BigDecimal amount, LocalDate date,
            ContentType contentType, String name) {
        super(gameId, amount, date);
        this.contentType = contentType;
        this.name = name;
    }

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
