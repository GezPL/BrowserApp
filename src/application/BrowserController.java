package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.FileChooser;

import java.io.*;
import java.net.*;

public class BrowserController {

    @FXML private ComboBox<String> methodBox;
    @FXML private TextField urlField;
    @FXML private TextArea bodyArea;
    @FXML private TextArea responseArea;
    @FXML private WebView webView;
    @FXML private TabPane tabPane;

    private WebEngine webEngine;

    @FXML
    public void initialize() {
        methodBox.getItems().addAll("GET", "POST", "HEAD");
        methodBox.setValue("GET");
        webEngine = webView.getEngine();
    }

    @FXML
    private void onSend() {
        String urlText = urlField.getText().trim();
        String method = methodBox.getValue();
        String requestBody = bodyArea.getText();

        if (urlText.isEmpty()) {
            responseArea.setText("⚠️ Vui lòng nhập URL trước!");
            tabPane.getSelectionModel().select(0);
            return;
        }

        try {
            // Nếu không có http:// thì tự thêm
            if (!urlText.startsWith("http://") && !urlText.startsWith("https://")) {
                urlText = "http://" + urlText;
            }

            // Nếu là GET/HEAD, ta có thể hiển thị trang web luôn
            if (method.equals("GET")) {
                try {
                    webEngine.load(urlText);
                    tabPane.getSelectionModel().select(1); // chuyển sang tab Web View
                } catch (Exception e) {
                    tabPane.getSelectionModel().select(0);
                    responseArea.setText("❌ Không thể tải trang web: " + e.getMessage());
                }
            }

            // Nếu là POST hoặc HEAD, ta dùng HttpURLConnection như cũ
            HttpURLConnection conn = (HttpURLConnection) new URL(urlText).openConnection();
            conn.setRequestMethod(method);
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            if ("POST".equalsIgnoreCase(method)) {
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                try (OutputStream os = conn.getOutputStream()) {
                    byte[] input = requestBody.getBytes("utf-8");
                    os.write(input, 0, input.length);
                }
            }

            if ("HEAD".equalsIgnoreCase(method)) {
                conn.connect();
                StringBuilder headers = new StringBuilder("HEADERS:\n");
                conn.getHeaderFields().forEach((k, v) -> headers.append(k).append(": ").append(v).append("\n"));
                responseArea.setText(headers.toString());
                tabPane.getSelectionModel().select(0);
                conn.disconnect();
                return;
            }

            int status = conn.getResponseCode();
            InputStream inputStream = (status < 400) ? conn.getInputStream() : conn.getErrorStream();

            StringBuilder response = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line).append("\n");
                }
            }

            StringBuilder result = new StringBuilder();
            result.append("HTTP ").append(status).append(" ").append(conn.getResponseMessage()).append("\n\n");
            result.append("=== HEADERS ===\n");
            conn.getHeaderFields().forEach((k, v) -> result.append(k).append(": ").append(v).append("\n"));
            result.append("\n=== BODY ===\n").append(response);

            responseArea.setText(result.toString());
            tabPane.getSelectionModel().select(0);

            conn.disconnect();

        } catch (Exception e) {
            responseArea.setText("❌ Lỗi khi tải trang hoặc gửi request:\n" + e.getMessage());
            tabPane.getSelectionModel().select(0);
        }
    }
    
    @FXML
    private void onSavePage() {
        try {
            String urlText = urlField.getText().trim();
            if (urlText.isEmpty()) {
                responseArea.setText("⚠️ Không có URL để lưu!");
                return;
            }

            // Dùng URL để tải nội dung HTML
            URL url = new URL(urlText);
            BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                content.append(line).append("\n");
            }
            in.close();

            // Chọn nơi lưu
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Lưu trang web");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("HTML Files", "*.html"));
            fileChooser.setInitialFileName("page.html");

            File file = fileChooser.showSaveDialog(webView.getScene().getWindow());
            if (file != null) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                    writer.write(content.toString());
                }
                responseArea.setText("✅ Đã lưu thành công: " + file.getAbsolutePath());
            }

        } catch (Exception e) {
            responseArea.setText("❌ Lỗi khi lưu trang: " + e.getMessage());
        }
    }

}
