package com.pranjal.AISupportService;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringAIConfig {

	@Bean
	public ChatClient chatclientBuilder(ChatClient.Builder builder,
			@Qualifier("googleGenAiChatModel") ChatModel chatModel) {
		
		return ChatClient.builder(chatModel).build();
		
		
	}
	
}
