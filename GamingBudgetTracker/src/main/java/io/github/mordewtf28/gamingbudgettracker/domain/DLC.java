package io.github.mordewtf28.gamingbudgettracker.domain;

import io.github.mordewtf28.gamingbudgettracker.exception.BlankFieldException;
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
        if(name == null || name.isBlank()){
            throw new BlankFieldException(name);
        }
        this.name = name;
    }

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
       YearMonth DLCmonth = YearMonth.from(getDate());
        if(month.equals(DLCmonth))
            return getAmount();
        
        return BigDecimal.ZERO;
    }

}
