package com.example.laba_1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView tvInfo;
    private EditText etInput;
    private Button bControl;

    private int secretNumber;
    private boolean gameOver = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInfo = findViewById(R.id.tvInfo);
        etInput = findViewById(R.id.etInput);
        bControl = findViewById(R.id.bControl);

        startNewGame();

        bControl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (gameOver) {
                    startNewGame();
                } else {
                    checkGuess();
                }
            }
        });
    }

    private void startNewGame() {
        secretNumber = new Random().nextInt(101); // число від 0 до 100
        tvInfo.setText(getString(R.string.try_to_guess));
        etInput.setText("");
        bControl.setText(getString(R.string.check_button));
        gameOver = false;
    }

    private void checkGuess() {
        String input = etInput.getText().toString();
        if (input.isEmpty()) {
            tvInfo.setText(getString(R.string.empty_input));
            return;
        }

        int guess = Integer.parseInt(input);

        if (guess < 0 || guess > 100) {
            tvInfo.setText(getString(R.string.wrong_range));
            return;
        }

        if (guess == secretNumber) {
            tvInfo.setText(getString(R.string.correct) + " " + secretNumber);
            bControl.setText(getString(R.string.play_more));
            gameOver = true;
        } else if (guess > secretNumber) {
            tvInfo.setText(getString(R.string.smaller));
        } else {
            tvInfo.setText(getString(R.string.bigger));
        }
    }
}
