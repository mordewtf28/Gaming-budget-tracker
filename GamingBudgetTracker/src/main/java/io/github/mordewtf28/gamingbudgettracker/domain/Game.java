
package io.github.mordewtf28.gamingbudgettracker.domain;

import io.github.mordewtf28.gamingbudgettracker.exception.BlankFieldException;
import io.github.mordewtf28.gamingbudgettracker.exception.NegativeValuesException;
import java.time.Duration;

public class Game {
    
    private String title;
    private String id;
    private GameState state;
    private Duration playedTime;

    public Game(String title, String id, GameState state, Duration playedTime) {
        if(title == null || title.isBlank()){
            throw new BlankFieldException(title);
        }
        this.title = title;
        this.id = id;
        this.state = state;
        if(playedTime.isNegative()){
            throw new NegativeValuesException("Played time", playedTime.toString());
        }
        this.playedTime = playedTime;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public GameState getState() {
        return state;
    }

    public Duration getPlayedTime() {
        return playedTime;
    }

    public void setState(GameState state) {
        this.state = state;
    }

    public void setPlayedTime(Duration playedTime) {
        this.playedTime = playedTime;
    }   
}
