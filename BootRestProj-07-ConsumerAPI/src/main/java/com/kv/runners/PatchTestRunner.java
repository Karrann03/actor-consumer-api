package com.kv.runners;


import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

public class PatchTestRunner implements CommandLineRunner {


	@Autowired
	private RestTemplate template;

	
	@Override
	public void run(String... args) throws Exception {

		//end point url
		String baseURL = 
				"http://localhost:8061/BootRestProj-06-ActorAPI-MiniProject/Actor-api/update/{hikePercent}/{id}";

		//Register The Request Factory
		template.setRequestFactory(new HttpComponentsClientHttpRequestFactory());
		
		//Invoke The Method
		ResponseEntity<String> resp = template.exchange(baseURL, HttpMethod.PATCH,null,String.class, 10.0,4);
		//get the details
		System.out.println("Response status Code : " + resp.getStatusCode());
		System.out.println("Response Body(Result) : " + resp.getBody());
		System.exit(0);
	}

}
