package com.svi.tictactoe.exceptions;

import com.svi.tictactoe.constant.ErrorMessages;

public class NotFoundException extends RuntimeException {

    public NotFoundException() {
        super(ErrorMessages.NOT_FOUND);
    }
}
