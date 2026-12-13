   
package io.github.mordewtf28.gamingbudgettracker.exception;

import java.math.BigDecimal;
import java.time.Duration;


public class NegativeValuesException extends RuntimeException {

    public NegativeValuesException(String name, Object value) {
        super("The value:" + value + " could not be less than zero in " + name);   
    }   
}
