package utils;

import constants.Message;

public final class Validation {

    private Validation() {
    }

    public static String getString(String input) throws Exception {
        if (input == null || input.trim().isEmpty()) {
            throw new Exception(Message.EMPTY_INPUT);
        }
        return input.trim();
    }
}
