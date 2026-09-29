package com.kavya.Tool_Calling.tools;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SimpleDateTimeTool {

    private Logger logger= LoggerFactory.getLogger(SimpleDateTimeTool.class);

    //Information Tool ->Tool used to Retrive Information
    @Tool(description="Get the current Date and time in users zone")
    public String getCurrentDateTime (){
        logger.info("Tool Calling");
        logger.info("Get the current Date and Time in users zone");
        return LocalDateTime.now()
                .atZone(LocaleContextHolder.getTimeZone().toZoneId())
                .toString();
    }

    //ActionTool ->tool used to perfrom Action
    @Tool(description = "Set the alarm for this given time")
    public void setAlaram(@ToolParam(description = "Time in ISO-8601 format") String time){
        LocalDateTime dateTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        logger.info("Set the alarm for given time {}",dateTime);

    }


    @Tool(description = "Set an alarm for the given date and time. " +
                    "The time must be provided in ISO-8601 date-time format.")
    public void setAlarm(@ToolParam(description = "Alarm date and time in ISO-8601 format, for example 2026-09-27T18:00:00") String time) {

        LocalDateTime dateTime =
                LocalDateTime.parse(time, DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        logger.info("ALARM TOOL CALLED");
        logger.info("Alarm set for {}", dateTime);
    }

}
