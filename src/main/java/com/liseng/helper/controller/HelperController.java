package com.liseng.helper.controller;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelperController {

    @GetMapping("getCurrentDateTime")
    public HashMap<String, Object> getCurrentDateTime() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String formattedDateTime = formatter.format(java.sql.Timestamp.valueOf(now));

        HashMap<String, Object> response = new HashMap<>();
        response.put("currentDateTime", formattedDateTime);
        return response;
    }
}
