import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class URLFetcherThread implements Runnable {

    private String url;

    public URLFetcherThread(String url) {
        this.url = url;
    }

    public void run() {
        String threadName = Thread.currentThread().getName();
        BufferedReader reader = null;

        try {
            URL urlObject = new URL(url);
            reader = new BufferedReader(new InputStreamReader(urlObject.openStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Thread [" + threadName + "]: Line from URL: " + line);
            }

        } catch (MalformedURLException e) {
            System.out.println("Thread [" + threadName + "]: Error - Invalid URL: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Thread [" + threadName + "]: Error - Could not read URL: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Thread [" + threadName + "]: Error - Could not close reader: " + e.getMessage());
                }
            }
        }
    }
}
