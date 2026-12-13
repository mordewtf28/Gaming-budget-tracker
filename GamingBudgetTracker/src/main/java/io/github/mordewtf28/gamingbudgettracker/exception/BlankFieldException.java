
package io.github.mordewtf28.gamingbudgettracker.exception;

public class BlankFieldException extends RuntimeException  {
    
    public BlankFieldException(String name){
        super("This field: " + name + " can not be blank, write its name");
    }
    
}
