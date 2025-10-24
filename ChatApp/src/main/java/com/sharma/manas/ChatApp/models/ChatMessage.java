package com.sharma.manas.ChatApp.models;

import lombok.Builder;

@Builder
public record ChatMessage(String content, String sender, MessageType type) {

}
