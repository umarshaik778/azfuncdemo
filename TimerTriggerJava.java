package com.example;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.TimerTrigger;
//import com.microsoft.azure.functions.TimerInfo;
import java.time.OffsetDateTime;

/**
 * Timer trigger example for Azure Functions (Java).
 */
public class TimerTriggerJava {

    @FunctionName("TimerTriggerJava")
    public void run(
            @TimerTrigger(name = "timerInfo", schedule = "*/15 * * * * *") String timerInfo,
            final ExecutionContext context) {

        context.getLogger().info("TimerTriggerJava executed at: " + java.time.OffsetDateTime.now());
        context.getLogger().info("  timerInfo (raw): " + timerInfo);
        context.getLogger().info(">> Running scheduled job (no TimerInfo class used)");
    }

}
