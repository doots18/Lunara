package com.example.Lunera.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Lunera.entity.DailyLog;
import com.example.Lunera.service.DailyLogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dailylog")
public class DailyLogController {

    private final DailyLogService dailyLogService;

    public DailyLogController(DailyLogService dailyLogService) {
        this.dailyLogService = dailyLogService;
    }

    @GetMapping("/")
    public String home() {
        return "hello";
    }

    @PostMapping("/submit")
    public DailyLog saveDailyLog(@RequestBody DailyLog dailylog) {
        return dailyLogService.saveDailyLog(dailylog);
    }

}
