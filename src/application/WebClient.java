package application;

import java.net.URI;
import java.net.http.*;
import java.util.regex.*;

public class WebClient {

    private final HttpClient client = HttpClient.newHttpClient();

    public String sendRequest(String url, String method) throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(url));

        HttpRequest request;

        switch (method) {
            case "POST":
                request = builder.POST(HttpRequest.BodyPublishers.noBody()).build();
                break;
            case "HEAD":
                request = builder.method("HEAD", HttpRequest.BodyPublishers.noBody()).build();
                break;
            default:
                request = builder.GET().build();
                break;
        }

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (method.equals("HEAD")) {
            return response.headers().map().toString();
        } else {
            String html = response.body();
            int length = html.length();
            int pCount = countTag(html, "p");
            int divCount = countTag(html, "div");
            int spanCount = countTag(html, "span");
            int imgCount = countTag(html, "img");

            return "Chiều dài HTML: " + length + "\n"
                    + "<p>: " + pCount + "\n"
                    + "<div>: " + divCount + "\n"
                    + "<span>: " + spanCount + "\n"
                    + "<img>: " + imgCount + "\n\n"
                    + "------ NỘI DUNG ------\n"
                    + html;
        }
    }

    private int countTag(String html, String tag) {
        Matcher m = Pattern.compile("<" + tag + "\\b", Pattern.CASE_INSENSITIVE).matcher(html);
        int count = 0;
        while (m.find()) count++;
        return count;
    }
}
