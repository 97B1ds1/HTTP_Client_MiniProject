package com.spring.httpclientsimple;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

@Component
public class TakeApi {
    public ArrayList<String> readUrls(String fileName) {
        ArrayList<String> urls = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                urls.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
        return urls;
    }
}
