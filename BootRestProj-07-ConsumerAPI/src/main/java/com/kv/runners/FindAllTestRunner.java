package com.kv.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.kv.vo.ActorVO;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;


public class FindAllTestRunner implements CommandLineRunner {

	@Autowired
	private RestTemplate template;
	
	
	@Override
	public void run(String... args) throws Exception {
		
			//end point url
		String baseURL = 
				"http://localhost:8061/BootRestProj-06-ActorAPI-MiniProject/Actor-api/show";

		ResponseEntity<String> resp = template.getForEntity(baseURL, String.class);
		
		//get the result
		String json_content = resp.getBody();
		System.out.println("result is  : " + json_content);
		System.out.println("status  : " + resp.getStatusCode());
		System.out.println("ClassName : " + resp.getClass());
		
		System.out.println("======================================");
		
		ResponseEntity<String> resp1 = template.exchange(baseURL, HttpMethod.GET,null, String.class);
		
		System.out.println("result is  : " + resp1.getBody());
		System.out.println("status  : " + resp1.getStatusCode());
		System.out.println("ClassName : " + resp1.getHeaders());
				
		System.out.println("=============Exchange Method====================");
		
	 	ResponseEntity<String> resp2 = template.exchange(baseURL, HttpMethod.GET, null, String.class);
		
	 	ObjectMapper mapper = new ObjectMapper();
	 	List<ActorVO> vo = mapper.readValue(resp2.getBody(),new TypeReference<List<ActorVO>>(){});
	 	vo.forEach(System.out::println);
	 	System.out.println("Status is " + resp2.getStatusCode());
	 	System.out.println("Headers " + resp2.getHeaders());
	 	
	 	System.exit(0);
		
	}
}
