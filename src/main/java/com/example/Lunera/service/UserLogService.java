package com.example.Lunera.service;

import java.time.LocalDate;
import org.springframework.stereotype.Service;
import com.example.Lunera.entity.UserLog;
import com.example.Lunera.repository.UserLogRepository;

@Service
public class UserLogService {

    private final UserLogRepository userLogRepository;

    public UserLogService(UserLogRepository userLogRepository) {
        this.userLogRepository = userLogRepository;
    }
    public void awardXp(String accountId, double xp) {

        UserLog progress = userLogRepository
                .findById(accountId)
                .orElseGet(() -> {
                    UserLog p = new UserLog();
                    p.setAccountId(accountId);
                    p.setLevel(1);
                    p.setTotalXp(0);
                    p.setDailyXp(0);
                    p.setLastXpReset(LocalDate.now());
                    return p;
                });

        // reset daily XP if new day
        if(!progress.getLastXpReset().equals(LocalDate.now())){
            progress.setDailyXp(0);
            progress.setLastXpReset(LocalDate.now());
        }

        double remainingDaily = 100 - progress.getDailyXp();
        double xpToAdd = Math.min(xp, remainingDaily);

        progress.setDailyXp(progress.getDailyXp() + xpToAdd);
        progress.setTotalXp(progress.getTotalXp() + xpToAdd);

        int newLevel = (int) ((progress.getTotalXp() / 500) + 1);
        progress.setLevel(newLevel);

        userLogRepository.save(progress);
    }

}
