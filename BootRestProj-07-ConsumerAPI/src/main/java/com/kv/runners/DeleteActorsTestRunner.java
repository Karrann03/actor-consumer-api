package com.kv.runners;


import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;



@Component
public class DeleteActorsTestRunner implements CommandLineRunner {


	@Autowired
	private RestTemplate template;

	
	@Override
	public void run(String... args) throws Exception {

		//end point url
		String baseURL = 
				"http://localhost:8061/BootRestProj-06-ActorAPI-MiniProject/Actor-api/delete/{id}";

		ResponseEntity<String> resp = template.exchange(baseURL, HttpMethod.DELETE, null, String.class,3);
		
		System.out.println("Response Status Code : " + resp.getStatusCode());
		System.out.println("Response Body : " + resp.getBody());
		
		System.exit(0);
	}

}
