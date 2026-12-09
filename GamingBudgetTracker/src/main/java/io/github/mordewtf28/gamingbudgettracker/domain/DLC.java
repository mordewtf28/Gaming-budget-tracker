package io.github.mordewtf28.gamingbudgettracker.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class DLC extends Expense {

    private ContentType contentType;

    public DLC(String gameId, BigDecimal amount, LocalDate date,
            ContentType contentType) {
        super(gameId, amount, date);
        this.contentType = contentType;
    }

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
