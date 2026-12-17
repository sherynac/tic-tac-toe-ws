package com.svi.constant;


public final class GameFileFormat {

    private GameFileFormat() {}

    public static final String FILE_DELIMITER = ",";
    public static final int GAME_ID_INDEX = 0;
    public static final int PLAYER_ID_INDEX = 1;
    public static final int PLAYER_NAME_INDEX = 2;
    public static final int SYMBOL_INDEX = 3;
    public static final int LOCATION_INDEX = 4;
    public static final int DATE_INDEX = 5;
    public static final int SIZE = 6;

    public static final String PLAYER_NAME_PATTERN = "^[^\\Q" + FILE_DELIMITER + "\\E\\r\\n]*$";

}
