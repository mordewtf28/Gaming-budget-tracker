
package io.github.mordewtf28.gamingbudgettracker.exception;

import java.time.LocalDate;

public class FutureDateException extends RuntimeException {
    
    public FutureDateException(LocalDate futureDate){
        super("The date: " + futureDate + "has not yet passed");    
    }
    
}
