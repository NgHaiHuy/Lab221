package utils;

import constants.Message;

public final class Validation {

    private Validation() {
    }

    public static int validatePositiveInteger(int number) throws Exception {
        if (number <= 0) {
            throw new Exception(Message.POSITIVE_NUMBER);
        }
        return number;
    }
}
