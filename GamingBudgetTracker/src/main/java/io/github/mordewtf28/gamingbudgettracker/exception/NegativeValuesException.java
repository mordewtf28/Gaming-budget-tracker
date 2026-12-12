   
package io.github.mordewtf28.gamingbudgettracker.exception;

import java.math.BigDecimal;
import java.time.Duration;


public class NegativeValuesException extends RuntimeException {

    public NegativeValuesException(BigDecimal amount) {
        super("Amount of any expense could not be negative");
        
    }
    public NegativeValuesException(Duration playedHours){
         super("Played hours could not be minor to 0");
    }
    
    
    
    
}
