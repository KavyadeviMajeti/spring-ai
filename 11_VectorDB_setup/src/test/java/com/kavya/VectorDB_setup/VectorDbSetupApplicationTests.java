package com.kavya.VectorDB_setup;

import com.kavya.VectorDB_setup.helper.Helper;
import com.kavya.VectorDB_setup.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class VectorDbSetupApplicationTests {

	@Autowired
	private ChatService chatService;

	@Test
	void saveDataToVectorDatabase() {
		System.out.println("saving data to database");
		this.chatService.saveData(Helper.getData());
		System.out.println("Data saved successfully");

	}

}
