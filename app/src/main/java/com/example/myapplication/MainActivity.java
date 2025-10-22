package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImage;
    private ImageView diceImage1;
    private TextView resultText;
    private Random random;
    private int messgaefornext;
    private Button next;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.diceImage);
        diceImage1 = findViewById(R.id.diceImage1);
        resultText = findViewById(R.id.resultText);
        Button rollButton = findViewById(R.id.rollButton);
        next = findViewById(R.id.nextlButton);

        random = new Random();

        next.setOnClickListener(v -> sendDatatoNext());
        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int diceNumber = random.nextInt(6) + 1;
        int diceNumber1 = random.nextInt(6) + 1;

        Animation shake = AnimationUtils.loadAnimation(this, R.anim.shake);
        Animation rotate = AnimationUtils.loadAnimation(this, R.anim.rotate);
        diceImage.startAnimation(shake);
        diceImage1.startAnimation(rotate);

        int resId = getResources().getIdentifier("dice_" + diceNumber, "drawable", getPackageName());
        int resId1 = getResources().getIdentifier("dice_" + diceNumber1, "drawable", getPackageName());
        diceImage.setImageResource(resId);
        diceImage1.setImageResource(resId1);

        int sum = diceNumber1 + diceNumber;
        messgaefornext = sum;
        resultText.setText("You rolled a " + sum);
    }

    private void sendDatatoNext() {
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("EXTRA_MESSAGE", messgaefornext);
        startActivity(intent);
    }
}
