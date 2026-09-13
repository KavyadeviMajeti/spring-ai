package com.kavya.PromptTemplates;

import com.kavya.PromptTemplates.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PromptTemplatesApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private ChatService chatService;


	@Test
	void testTemplateRender(){
		System.out.println("Template Renderer");
		String output = this.chatService.promptTemplate();
		System.out.println(output);


	}
}
