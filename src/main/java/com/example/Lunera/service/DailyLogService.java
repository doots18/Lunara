package com.example.Lunera.service;

import com.example.Lunera.entity.DailyLog;
import com.example.Lunera.repository.DailyLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Service
public class DailyLogService {

    private final DailyLogRepository dailyLogRepository;
    private final UserLogService userLogService;

    private int calculateXp(DailyLog newLog, DailyLog existingLog) {

        int xp = 0;

        try {

            var fields = DailyLog.class.getDeclaredFields();

            int xpFieldCount = 0;

            // count only fields that should give XP
            for (var field : fields) {

                String name = field.getName();

                if (name.equals("id") || name.equals("accountId") || name.equals("date"))
                    continue;

                xpFieldCount++;
            }

            double xpPerField = 100.0 / xpFieldCount;

            for (var field : fields) {

                field.setAccessible(true);

                String name = field.getName();

                if (name.equals("id") || name.equals("accountId") || name.equals("date"))
                    continue;

                Object newValue = field.get(newLog);
                Object oldValue = field.get(existingLog);

                if (newValue != null && oldValue == null) {
                    field.set(existingLog, newValue);
                    xp += xpPerField;
                }
            }

        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        return xp;
    }

    public DailyLogService(DailyLogRepository dailyLogRepository, UserLogService userLogService) {
        this.dailyLogRepository = dailyLogRepository;
        this.userLogService = userLogService;
    }

    public Optional<DailyLog> getDailyLog(String accountId, LocalDate date) {
        return dailyLogRepository.findByAccountIdAndDate(accountId, date);
    }

    public DailyLog saveDailyLog(DailyLog dailyLog) {

        //LocalDate today = LocalDate.now();

        Optional<DailyLog> existingLog = dailyLogRepository.findByAccountIdAndDate(dailyLog.getAccountId(), dailyLog.getDate());

        if (existingLog.isPresent()) {

            // update existing log
            DailyLog log = existingLog.get();
            int xpEarned = calculateXp(dailyLog, log);
            if (xpEarned > 0) {
                userLogService.awardXp(log.getAccountId(), xpEarned);
            }
            return dailyLogRepository.save(log);

        } else {

            // create new log
            dailyLog.setId(UUID.randomUUID().toString());
            //dailyLog.setDate(today);
            int xpEarned = calculateXp(dailyLog, new DailyLog());
            if (xpEarned > 0) {
                userLogService.awardXp(dailyLog.getAccountId(), xpEarned);
            }

            return dailyLogRepository.save(dailyLog);
        }
    }
}
