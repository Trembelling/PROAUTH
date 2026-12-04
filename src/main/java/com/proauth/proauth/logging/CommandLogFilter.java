package com.proauth.proauth.logging;

import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.filter.AbstractFilter;
import org.apache.logging.log4j.message.Message;

public class CommandLogFilter extends AbstractFilter {

    @Override
    public Result filter(LogEvent event) {
        Message message = event.getMessage();
        return message != null && SensitiveCommandLog.hasSensitiveServerArguments(message.getFormattedMessage())
                ? Result.DENY
                : Result.NEUTRAL;
    }
}
