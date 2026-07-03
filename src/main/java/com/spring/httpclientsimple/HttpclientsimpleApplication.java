package com.spring.httpclientsimple;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootApplication
public class HttpclientsimpleApplication implements CommandLineRunner {
    private final TakeApi takeApi;
    private final ResultWriter resultWriter;

    public HttpclientsimpleApplication(TakeApi takeApi, ResultWriter resultWriter) {
        this.takeApi = takeApi;
        this.resultWriter = resultWriter;
    }

    public static void main(String[] args) {
        SpringApplication.run(HttpclientsimpleApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        ArrayList<String> urls = takeApi.readUrls("input.txt");
        ExecutorService executor = Executors.newFixedThreadPool(15);
        for (String url : urls) {
            ApiTask task = new ApiTask("GET", url, this.resultWriter);
            ApiTask task1 = new ApiTask("POST", url, this.resultWriter);
            ApiTask task2 = new ApiTask("DELETE", url, this.resultWriter);
            ApiTask task3 = new ApiTask("PUT", url, this.resultWriter);

            executor.execute(task);
            executor.execute(task1);
            executor.execute(task2);
            executor.execute(task3);

        }
        executor.shutdown();
    }
}
