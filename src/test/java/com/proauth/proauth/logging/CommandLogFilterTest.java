package com.proauth.proauth.logging;

import org.apache.logging.log4j.core.Filter;
import org.apache.logging.log4j.core.impl.Log4jLogEvent;
import org.apache.logging.log4j.message.SimpleMessage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandLogFilterTest {
    private final CommandLogFilter filter = new CommandLogFilter();

    @Test
    void filtersArgumentsForSensitiveCommandsAndTheirAliases() {
        for (String label : new String[]{
                "register", "reg", "r", "login", "l", "auth",
                "changepassword", "changepass", "cpw", "passwd",
                "2fa", "telegram", "tg", "fa", "ProAuth:LoGiN"
        }) {
            assertEquals(Filter.Result.DENY, filter("TestPlayer issued server command: /" + label + " example"));
            assertEquals("/" + label + " [HIDDEN]",
                    SensitiveCommandLog.formatForAudit(label, new String[]{"example"}));
        }
    }

    @Test
    void doesNotFilterOtherServerCommandsOrSanitizedAuditEntries() {
        assertEquals(Filter.Result.NEUTRAL, filter("TestPlayer issued server command: /login"));
        assertEquals(Filter.Result.NEUTRAL, filter("TestPlayer issued server command: /loginhelp example"));
        assertEquals(Filter.Result.NEUTRAL, filter("[ProAuth] TestPlayer ran /register [HIDDEN]"));
        assertEquals("/logout", SensitiveCommandLog.formatForAudit("logout", new String[0]));
        assertEquals("/proauth lastlogin TestPlayer",
                SensitiveCommandLog.formatForAudit("proauth", new String[]{"lastlogin", "TestPlayer"}));
    }

    private Filter.Result filter(String message) {
        return filter.filter(Log4jLogEvent.newBuilder().setMessage(new SimpleMessage(message)).build());
    }
}
