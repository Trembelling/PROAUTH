package com.proauth.proauth.logging;

import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/** Shared classification for server command messages and ProAuth's own audit log. */
public final class SensitiveCommandLog {
    private static final Set<String> SENSITIVE_LABELS = Set.of(
            "register", "reg", "r",
            "login", "l", "auth",
            "changepassword", "changepass", "cpw", "passwd",
            "2fa", "telegram", "tg", "fa"
    );
    private static final Pattern SERVER_COMMAND = Pattern.compile(
            "\\bissued server command:\\s*/([^\\s]+)\\s+\\S", Pattern.CASE_INSENSITIVE);

    private SensitiveCommandLog() {
    }

    private static boolean isSensitive(String label) {
        int namespace = label.lastIndexOf(':');
        return SENSITIVE_LABELS.contains(label.substring(namespace + 1).toLowerCase(Locale.ROOT));
    }

    static boolean hasSensitiveServerArguments(String message) {
        if (message == null) {
            return false;
        }
        var matcher = SERVER_COMMAND.matcher(message);
        while (matcher.find()) {
            if (isSensitive(matcher.group(1))) {
                return true;
            }
        }
        return false;
    }

    public static String formatForAudit(String label, String[] arguments) {
        if (arguments.length == 0) {
            return "/" + label;
        }
        return "/" + label + " " + (isSensitive(label) ? "[HIDDEN]" : String.join(" ", arguments));
    }
}
