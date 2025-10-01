package com.nationwide.nationwide_server.core.util;


import org.apache.commons.lang3.time.DateFormatUtils;

import java.sql.Date;
import java.sql.Timestamp;

public class TimeUtil {

    public static String TimeStampFormat(Timestamp timestamp){
        if(timestamp == null) return  "";

        Date currentData = new Date(timestamp.getTime());
        return DateFormatUtils.format(currentData, "yyyy년MM월dd일 HH:mm:ss");
    }
}
