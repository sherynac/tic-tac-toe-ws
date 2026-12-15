package com.svi.tictactoe.exceptions;

public class GameNotFound extends RuntimeException {
    public GameNotFound(String message) {
        super(message);
    }
}
