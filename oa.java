package com.bajajfinserv.oa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class BajajFinservApp implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();

    public static void main(String[] args) {
        SpringApplication.run(BajajFinservApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Step 1: Generate webhook
        String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> body = new HashMap<>();
        body.put("name", "Saiteja");   // ✅ your name
        body.put("regNo", "451");      // ✅ your regNo
        body.put("email", "your_email@example.com"); // ✅ replace with your email

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(generateUrl, request, Map.class);

        String webhookUrl = (String) response.getBody().get("webhook");
        String accessToken = (String) response.getBody().get("accessToken");

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken);

        // Step 2: Solve SQL (Question 1) → put your query here
        String finalSqlQuery = "YOUR_SQL_QUERY_HERE"; // ✅ replace this after solving

        // Step 3: Submit solution
        HttpHeaders submitHeaders = new HttpHeaders();
        submitHeaders.setContentType(MediaType.APPLICATION_JSON);
        submitHeaders.setBearerAuth(accessToken); // attach JWT

        Map<String, String> submitBody = new HashMap<>();
        submitBody.put("finalQuery", finalSqlQuery);

        HttpEntity<Map<String, String>> submitRequest = new HttpEntity<>(submitBody, submitHeaders);

        ResponseEntity<String> submitResponse = restTemplate.postForEntity(
                "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA",
                submitRequest,
                String.class
        );

        System.out.println("Submission Response: " + submitResponse.getBody());
    }
}
