import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/*
Крч, сделай приложение, которое отправляет http запрос на любое веб api.
От туда ты получаешь ответ. Потом запиши ответ в txt файл.
Не юзай никакие либы, только сухая джава и ее дефолтные пакеты.
Желательно учесть ООП, то есть не писать всю бизнес логику в main методе,
а разделить на классы.
 */
public class Main{

    private static final String POSTS_API_URL = "https://cat-fact.herokuapp.com/";

    public static void getInfo(){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(POSTS_API_URL))
                .build();
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"));
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            writer.write(response.body());
            writer.close();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        getInfo();

    }
}