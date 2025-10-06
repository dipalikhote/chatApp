package com.tka.webConfig;

import org.springframework.web.bind.annotation.GetMapping;

public class ChatController {
	
	// This mapping serves the index.html page when you visit "/"
    @GetMapping("/")
    public String getChatPage() {
        return "index.html"; 
    }
}
