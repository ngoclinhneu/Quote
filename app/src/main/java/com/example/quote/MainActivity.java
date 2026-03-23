package com.example.quote;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    TextView txtQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtQuote = findViewById(R.id.txtQuote);
        getRandomQuote();
    }

    private void getRandomQuote() {
        new Thread(() -> {
            try {
                URL url = new URL("https://dummyjson.com/quotes/random");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream())
                );
                StringBuilder result = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
                reader.close();

                JSONObject json = new JSONObject(result.toString());
                String quote = json.getString("quote");
                String author = json.getString("author");

                runOnUiThread(() ->
                        txtQuote.setText("\"" + quote + "\"\n\n- " + author)
                );

            } catch (Exception e) {
                runOnUiThread(() ->
                        txtQuote.setText("Lỗi tải dữ liệu!")
                );
            }
        }).start();
    }
}