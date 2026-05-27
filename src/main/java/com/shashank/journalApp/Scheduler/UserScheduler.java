package com.shashank.journalApp.Scheduler;

import com.shashank.journalApp.Chache.AppCache;
import com.shashank.journalApp.entity.JournalEntry;
import com.shashank.journalApp.entity.User;
import com.shashank.journalApp.enums.Sentiment;
import com.shashank.journalApp.journalRepositary.UserRepositoryImpl;
import com.shashank.journalApp.service.EmailService;
import com.shashank.journalApp.service.SentimentalAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UserScheduler {

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepositoryImpl userRepository;

    @Autowired
    private SentimentalAnalysisService sentimentalAnalysisService;

    @Autowired
    private AppCache appCache;

    @Scheduled(cron = "0 0 9 ? * SUN")
    public void fetchUsersAndSendMail() {

        List<User> users = userRepository.findUserForSA();

        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);

        for(User user : users){

            List<JournalEntry> journalEntries = user.getJournalEntries();

            List<Sentiment> sentiments = journalEntries.stream()
                    .filter(x -> x.getDate()!=null &&
                            x.getDate().isAfter(sevenDaysAgo))
                    .map(JournalEntry::getSentiment)
                    .filter(x -> x != null)
                    .collect(Collectors.toList());

            Map<Sentiment,Integer> sentimentCounts = new HashMap<>();

            for(Sentiment sentiment : sentiments){
                sentimentCounts.put(
                        sentiment,
                        sentimentCounts.getOrDefault(sentiment,0)+1
                );
            }

            Sentiment mostFrequentSentiment = null;
            int maxCount = 0;

            for(Map.Entry<Sentiment,Integer> entry : sentimentCounts.entrySet()){

                if(entry.getValue() > maxCount){
                    maxCount = entry.getValue();
                    mostFrequentSentiment = entry.getKey();
                }
            }

            if(mostFrequentSentiment != null){
                emailService.mailSender(
                        user.getEmail(),
                        "Sentiment for last 7 days",
                        mostFrequentSentiment.toString()
                );
            }
        }
    }

    @Scheduled(cron = "0 5 9 ? * SUN")
    public void clearAppCache(){
        appCache.init();
    }
}