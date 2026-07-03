package com.spring.httpclientsimple;

import ch.qos.logback.core.joran.spi.HttpUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

import static org.springframework.http.MediaType.APPLICATION_JSON;

public class ApiTask implements Runnable {
    RestClient restClient = RestClient.create();
    String methodType;
    String url;
    ResultWriter resultWriter;
    String responseEntity;

    public ApiTask(String methodType, String url, ResultWriter resultWriter) {
        this.methodType = methodType;
        this.url = url;
        this.resultWriter = resultWriter;
    }

    public void run(){
        Info info = new Info("Viktor", "dsfafds@gmail.com", 1);
        try {
            switch (methodType) {
                case "GET" -> responseEntity = restClient.get()
                        .uri( url + "/users")
                        .retrieve()
                        .body(String.class);

                case "POST" ->responseEntity = restClient.post()
                        .uri(url + "/users")
                        .contentType(APPLICATION_JSON)
                        .body(info)
                        .retrieve()
                        .body(String.class);
                case "DELETE" -> responseEntity = restClient.delete()
                        .uri( url + "/users/" + 3)
                        .retrieve()
                        .body(String.class);
                case "PUT" -> responseEntity = restClient.put()
                        .uri(url + "/users/" + 2)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(info)
                        .retrieve()
                        .body(String.class);
                default -> System.out.println("There is no such a method");
            }
            String result = url + " " + methodType + ": " + responseEntity + "\n";
            resultWriter.write(result);
        } catch (Exception e) {
            System.out.println("The Problem is in " + url + ": " + e.getMessage());
        }
    }
}
