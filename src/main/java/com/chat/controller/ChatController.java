package com.chat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.chat.model.ChatMessage;
import com.chat.model.JoinRequest;

@Controller
public class ChatController {


	
	@Autowired
	private SimpMessagingTemplate messagingTemplate;
	
	@GetMapping("/")
	public String messagePage() {
		return "message";
	}
	
	@MessageMapping("/join")
	public void joinGroup(JoinRequest joinRequest) {

	    ChatMessage msg = new ChatMessage();

	    msg.setSender("System");
	    msg.setGroupId(joinRequest.getGroupId());
	    msg.setContent(
	            joinRequest.getUsername()
	            + " joined the group");

	    messagingTemplate.convertAndSend(
	            "/topic/group/" +
	            joinRequest.getGroupId(),
	            msg
	    );
	}
	
	@MessageMapping("/send")
	public void sendMessage(ChatMessage message) {
		String destination = "/topic/group/" + message.getGroupId();

        messagingTemplate.convertAndSend(
                destination,
                message
        );
	}

	
}
