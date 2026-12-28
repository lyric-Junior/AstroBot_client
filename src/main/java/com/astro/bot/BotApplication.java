package com.astro.bot;

import com.astro.bot.respository.kanban.NotificationRepo;
import com.astro.bot.respository.primary.ClientRepo;
import com.astro.bot.respository.register.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
public class BotApplication {

	public static void main(String[] args) {
		SpringApplication.run(BotApplication.class, args);
	}

	@Autowired
	private NotificationRepo notifyRepo;

	@Autowired
	private ChatRepo chatRepo;

	@Scheduled(fixedRate = 86_400_000)
	public void verifyOlderRegister(){

		//Verify for older chats and messages

	}
}
