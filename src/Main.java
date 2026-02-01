import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
Refactor for OOP compliance.

Concurrent multi-threaded request execution.

Source target API URLs from input.txt.

Output format: url METHOD: response.

Thread-safe synchronized file output.
 */
public class Main{

    //String requestBody = "{\"name\": \"Apple iPhone 11, 64GB\", \"data\": {\"price\": 400, \"color\": \"Purple\"}}";
    public static void main(String[] args){
        TakeApi apis = new TakeApi("input.txt");
        System.out.println(apis.getUrls());
        ExecutorService executor = Executors.newFixedThreadPool(10);
        for (String url: apis.getUrls()){
            executor.execute(new ApiTask(url, "GET"));
            executor.execute(new ApiTask(url, "POST"));
            executor.execute(new ApiTask(url, "DELETE"));
            executor.execute(new ApiTask(url, "PUT"));

                }
        executor.shutdown();


    }


}

