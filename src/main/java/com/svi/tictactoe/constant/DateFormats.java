package com.svi.tictactoe.constant;

import java.time.format.DateTimeFormatter;

public final class DateFormats {

    public static final String DATE_SAVE_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final DateTimeFormatter DATE_SAVE_FORMATTER =
            DateTimeFormatter.ofPattern(DATE_SAVE_PATTERN);

    private DateFormats() {
    }
}
