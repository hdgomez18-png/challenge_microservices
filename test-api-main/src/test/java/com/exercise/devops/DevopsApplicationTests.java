package com.exercise.devops;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
class DevopsApplicationTests {

	@Autowired
	private MockMvc mockMvc;


	@Test
	void postTest_returnsMessage() throws Exception {
		String body = "{ \"message\": \"hello world\", \"to\": \"userA\", \"from\": \"userB\", \"timeToLifeSec\": 60 }";


		mockMvc.perform(post("/test")
						.contentType(MediaType.APPLICATION_JSON)
						.content(body))
				.andExpect(status().isOk())
				.andExpect(content().json("{\"message\":\"hello world\"}"));
	}

}
