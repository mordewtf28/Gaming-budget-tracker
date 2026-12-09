package domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

public class Suscription extends Expense {

    private LocalDate startDate;
    private LocalDate cancellationDate;
    private SuscriptionType suscriptionType;

    public Suscription(String gameId, BigDecimal amount, LocalDate date,
            LocalDate startDate, LocalDate cancellationDate,
            SuscriptionType suscriptionType) {
        super(gameId, amount, date);
        this.startDate = startDate;
        this.cancellationDate = cancellationDate;
        this.suscriptionType = suscriptionType;

    }

    @Override
    public BigDecimal calculateEquivalentMontlyCost(YearMonth month) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
