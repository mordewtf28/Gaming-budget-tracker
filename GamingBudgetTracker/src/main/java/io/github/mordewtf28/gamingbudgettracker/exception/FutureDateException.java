
package io.github.mordewtf28.gamingbudgettracker.exception;

import java.time.LocalDate;

public class FutureDateException extends RuntimeException {
    
    public FutureDateException(LocalDate date){
        super("The date could not pass" + LocalDate.now());    
    }
    
}
