package com.example.javaandroidapp;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    EditText fname, myemail;
    Button bt;
    TextView result_textview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fname = findViewById(R.id.fname);
        myemail = findViewById(R.id.myemail);
        bt = findViewById(R.id.bt);
        result_textview = findViewById(R.id.result_textview);

        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = fname.getText().toString();
                String email = myemail.getText().toString();
                new PostDataTask().execute("register", name, email);
            }
        });
    }

    private class PostDataTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            String url_rgister = "https://abajifartech.com/mad/insert_data.php";
            String url_update = "https://abajifartech.com/mad/update_data_test.php";
            String url_delete = "https://abajifartech.com/mad/delete_data_test.php";
            String operation = params[0];
            String name = params[1];
            String email = params[2];

            if ("register".equals(operation)) {
                try {
                    // Create URL object
                    URL url = new URL(url_rgister);

                    // Open connection
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("POST");
                    connection.setDoOutput(true);
                    connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

                    // Prepare POST data
                    String postData = "name=" + name + "&email=" + email;

                    // Write data to output stream
                    OutputStream outputStream = connection.getOutputStream();
                    outputStream.write(postData.getBytes());
                    outputStream.flush();
                    outputStream.close();

                    // Read the response
                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String line;

                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }

                    reader.close();
                    connection.disconnect();

                    return response.toString();

                } catch (Exception e) {
                    // Log.e(TAG, "Error posting data", e);
                    return null;
                }
            }

            return null;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);

            if (result != null) {
                result_textview.setText(result);
                // Log.d(TAG, "Server Response: " + result);
            } else {
                // Log.e(TAG, "Failed to get server response");
            }
        }
    }
}
