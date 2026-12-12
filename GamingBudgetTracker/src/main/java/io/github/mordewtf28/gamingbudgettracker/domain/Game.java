
package io.github.mordewtf28.gamingbudgettracker.domain;

import java.time.Duration;

public class Game {
    
    private String title;
    private String id;
    private GameState state;
    private Duration playedHours;

    public Game(String title, String id, GameState state, Duration playedHours) {
        this.title = title;
        this.id = id;
        this.state = state;
        this.playedHours = playedHours;
    }
    
}
