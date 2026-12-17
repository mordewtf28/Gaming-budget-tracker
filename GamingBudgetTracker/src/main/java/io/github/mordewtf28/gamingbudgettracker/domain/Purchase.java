
package io.github.mordewtf28.gamingbudgettracker.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class Purchase extends Expense {

    public Purchase(String gameId, BigDecimal amount, LocalDate date) {
        super(gameId, amount, date);
    }  

    @Override
    public BigDecimal calculateEquivalentMonthlyCost(YearMonth month) {
        YearMonth purchaseMonth = YearMonth.from(getDate());
        if(month.equals(purchaseMonth))
            return getAmount();
        
        return BigDecimal.ZERO;
    }
    
    
}
