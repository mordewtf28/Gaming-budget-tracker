
package io.github.mordewtf28.gamingbudgettracker.domain;

import io.github.mordewtf28.gamingbudgettracker.exception.BlankFieldException;
import io.github.mordewtf28.gamingbudgettracker.exception.NegativeValuesException;
import java.time.Duration;

public class Game {
    
    private String title;
    private String id;
    private GameState state;
    private Duration playedHours;

    public Game(String title, String id, GameState state, Duration playedHours) {
        if(title == null || title.isBlank()){
            throw new BlankFieldException(title);
        }
        this.title = title;
        this.id = id;
        this.state = state;
        if(playedHours.isNegative()){
            throw new NegativeValuesException("Played hours", playedHours.toString());
        }
        this.playedHours = playedHours;
    }
    
}
