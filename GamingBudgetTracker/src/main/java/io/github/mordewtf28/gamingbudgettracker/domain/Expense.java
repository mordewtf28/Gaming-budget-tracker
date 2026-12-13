
package io.github.mordewtf28.gamingbudgettracker.domain;

import io.github.mordewtf28.gamingbudgettracker.exception.FutureDateException;
import io.github.mordewtf28.gamingbudgettracker.exception.NegativeValuesException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;


public abstract class Expense {
    
    private String gameId;
    private BigDecimal amount;
    private LocalDate date;

    public Expense(String gameId, BigDecimal amount, LocalDate date) {
        this.gameId = gameId;
       if(amount.signum() < 0){
           throw new NegativeValuesException("Amount", amount);
       }
        this.amount = amount;
        if(date.isAfter(LocalDate.now())){
            throw new FutureDateException(date);
        }
        this.date = date;
    }

    public abstract BigDecimal calculateEquivalentMonthlyCost(YearMonth month);

    public String getGameId() {
        return gameId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
     
}