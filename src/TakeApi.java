import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class TakeApi {
    private ArrayList<String> urls = new ArrayList<>();
    //private StringBuilder sb = new StringBuilder("");
    public TakeApi(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                urls.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    public ArrayList<String> getUrls() {
        return urls;
    }
}
