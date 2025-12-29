package com.kv.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.kv.vo.ActorVO;

import tools.jackson.databind.ObjectMapper;

public class FindByIdTestRunner implements CommandLineRunner {

	@Autowired
	private RestTemplate template;
	
	@Override
	public void run(String... args) throws Exception {
		//end point url
	String baseURL = 
			"http://localhost:8061/BootRestProj-06-ActorAPI-MiniProject/Actor-api/show/{id}";

		//Consume the end point
		ResponseEntity<String> resp = template.getForEntity(baseURL, String.class,1);
		
		//get the result
		String json_content = resp.getBody();
		System.out.println("result is  : " + json_content);
		System.out.println("status  : " + resp.getStatusCode());
		System.out.println("ClassName : " + resp.getClass());
		
		System.out.println("======================================");
		
		String json_content1 = template.getForObject(baseURL, String.class,1);
		System.out.println("result is  : " + json_content1); // object Comes in the form of JSON Object
		
		//convert JSON Object to java Object
		
		ObjectMapper mapper = new ObjectMapper();
		ActorVO vo = mapper.readValue(json_content1, ActorVO.class);
		System.out.println(vo);
		
		System.out.println("==========================================");
		
		ResponseEntity<String> resp1 = template.exchange(baseURL, HttpMethod.GET,null, String.class,1);
		
		System.out.println("result is  : " + resp1.getBody());
		System.out.println("status  : " + resp1.getStatusCode());
		System.out.println("ClassName : " + resp1.getHeaders());
		
		System.out.println("============================================");
		
		ResponseEntity<ActorVO> resp2 = template.exchange(baseURL, HttpMethod.GET,null, ActorVO.class,1);
		
		System.out.println("result is  : " + resp2.getBody());
		System.out.println("status  : " + resp2.getStatusCode());
		System.out.println("ClassName : " + resp2.getHeaders());
		
		System.exit(0);
	}
}
