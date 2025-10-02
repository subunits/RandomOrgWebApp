package com.example.random;

import java.io.*;
import java.net.*;
import jakarta.json.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/random")
public class RandomApiKeyServlet extends HttpServlet {

    private static final String API_URL = "https://api.random.org/json-rpc/4/invoke";
    private static final String API_KEY = "YOUR_FREE_API_KEY"; // <-- put your key here

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        JsonObject requestBody = Json.createObjectBuilder()
            .add("jsonrpc", "2.0")
            .add("method", "generateIntegers")
            .add("params", Json.createObjectBuilder()
                .add("apiKey", API_KEY)
                .add("n", 5)
                .add("min", 1)
                .add("max", 100)
                .add("replacement", true))
            .add("id", 1)
            .build();

        URL url = new URL(API_URL);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        try (OutputStream os = con.getOutputStream()) {
            os.write(requestBody.toString().getBytes("UTF-8"));
        }

        StringBuilder responseText = new StringBuilder();
        try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
            String line;
            while ((line = in.readLine()) != null) {
                responseText.append(line);
            }
        }

        resp.setContentType("application/json");
        resp.getWriter().println(responseText.toString());
    }
}
