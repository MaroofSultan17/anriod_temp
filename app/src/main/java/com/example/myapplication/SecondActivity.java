package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView messageRecieved;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);

        messageRecieved = findViewById(R.id.messageRecieved);

        Intent intent = getIntent();
        int sum = intent.getIntExtra("EXTRA_MESSAGE", 0);

        String messageToShow = "The sum is: " + sum;
        messageRecieved.setText(messageToShow);
    }
}
