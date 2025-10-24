package com.sharma.manas.ChatApp.listener;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import com.sharma.manas.ChatApp.models.ChatMessage;
import com.sharma.manas.ChatApp.models.MessageType;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class WebSocketEventListner {

	
	
	private final SimpMessageSendingOperations messageTemplate;
	
	
	public WebSocketEventListner(SimpMessageSendingOperations messageTemplate) {
		super();
		this.messageTemplate = messageTemplate;
	}


	@EventListener
	public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
		
		log.info("Printing event {}",event);
		StompHeaderAccessor headAccessor=StompHeaderAccessor.wrap(event.getMessage());
		String username=(String)headAccessor.getSessionAttributes().get("username");
		if(username!=null) {
			log.info("User disconnected is ",username);
			var chatMessage=ChatMessage.builder()
					.sender(username)
					.type(MessageType.LEFT)
					.build();
			messageTemplate.convertAndSend("/topic/public",chatMessage);
		}
	}
}
