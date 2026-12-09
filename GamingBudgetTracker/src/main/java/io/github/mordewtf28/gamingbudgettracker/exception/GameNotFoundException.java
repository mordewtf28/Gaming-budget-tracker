package io.github.mordewtf28.gamingbudgettracker.exception;

public class GameNotFoundException extends Exception {

    public GameNotFoundException(String gameId) {
        super("Game not found with id: " + gameId);
    }

}
