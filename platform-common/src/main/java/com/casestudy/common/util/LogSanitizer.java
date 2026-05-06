package com.casestudy.common.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LogSanitizer {

    private static final Logger LOGGER = LoggerFactory.getLogger(LogSanitizer.class);

    private LogSanitizer() {
    }

    public static String maskEmail(final String email) {
        if (email == null || !email.contains("@")) {
            LOGGER.debug("Email was null or invalid for masking.");
            return "N/A";
        }
        final int splitIndex = email.indexOf('@');
        final String maskedPrefix = email.substring(0, 1) + "***";
        return maskedPrefix + email.substring(splitIndex);
    }
}
