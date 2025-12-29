package com.kv.runners;


import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.kv.vo.ActorVO;

import tools.jackson.databind.ObjectMapper;

public class SaveActorsTestRunner implements CommandLineRunner {


	@Autowired
	private RestTemplate template;

	
	@Override
	public void run(String... args) throws Exception {

		//end point url
		String baseURL = 
				"http://localhost:8061/BootRestProj-06-ActorAPI-MiniProject/Actor-api/save";

			//Jspn Body COntent
		String jsonData1= "{"
		        + "\"name\":\"Karan Verma\","
		        + "\"addrs\":\"Hyderabad, Telangana\","
		        + "\"renumeration\":55000.75,"
		        + "\"dob\":\"1999-08-15\""
		        + "}";
		
		ActorVO vo = new ActorVO();
		vo.setName("Prashant Rao");
		vo.setAddrs("Bilaspur");
		vo.setDob(LocalDate.of(2002, 01, 13));
		vo.setRenumeration(11.5d);
		
		ObjectMapper mapper = new ObjectMapper();
		 String jsonData= mapper.writeValueAsString(vo);
		//prepare HttpHeaders 
		HttpHeaders headers = new HttpHeaders();
		
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		//preapre Http Entity Object Having Headers, Body
		
		HttpEntity<String> entity = new HttpEntity<String>(jsonData,headers);
		// Consume The EndPoint
		ResponseEntity<String> resp = template.exchange(baseURL, HttpMethod.POST, entity, String.class);
		
		System.out.println("Content " + jsonData);
		System.out.println("Result is " + resp.getBody());	
		System.out.println("Headers " + resp.getHeaders());	
		
		System.exit(0);
	}

}
