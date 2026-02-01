import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiTask implements Runnable{
    private String url= "";
    private String methodType = "";

    static HttpClient client = HttpClient.newHttpClient();

    public ApiTask(String url, String methodType) {
        this.url = url;
        this.methodType = methodType;
    }

    public void run(){
        HttpRequest request = null;
        HttpResponse<String> response;
        String jsonBodyput = "{\"name\": \"Apple iPhone 11, 64GB\", \"data\": {\"price\": 400, \"color\": \"Purple\"}}";
       try {
           if (methodType.equals("GET")){
                request = HttpRequest.newBuilder()
                       .GET()
                       .uri(URI.create(url))
                       .build();

           }
           else if (methodType.equals("POST")){
                request = HttpRequest.newBuilder()
                       .POST(java.net.http.HttpRequest.BodyPublishers.ofString(jsonBodyput))
                       .uri(URI.create(url))
                       .build();

           }
           else if (methodType.equals("DELETE")){
               request = HttpRequest.newBuilder()
                       .DELETE()
                       .uri(URI.create(url))
                       .build();

           }
           else if (methodType.equals("PUT")){
                request = HttpRequest.newBuilder()
                       .PUT(java.net.http.HttpRequest.BodyPublishers.ofString(jsonBodyput))
                       .uri(URI.create(url))
                       .build();

           }
           else System.out.println("There is no such a method");

           response = client.send(request, HttpResponse.BodyHandlers.ofString());
           String result = url + " " + methodType + ": " + response.body() + "\n";
           ResultWriter.write(result);
       } catch (Exception e) {
           throw new RuntimeException(e);
       }


    }

}
