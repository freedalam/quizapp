package com.example.quizapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    RadioGroup Q1, Q2, Q3, Q4, Q5;
    Button button;
    TextView text;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Q1 = findViewById(R.id.Q1);
        Q2 = findViewById(R.id.Q2);
        Q3 = findViewById(R.id.Q3);
        Q4 = findViewById(R.id.Q4);
        Q5 = findViewById(R.id.Q5);
        button = findViewById(R.id.button);
        text = findViewById(R.id.text);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int score = 0;

                if (Q1.getCheckedRadioButtonId() == R.id.q1b) score++;
                if (Q2.getCheckedRadioButtonId() == R.id.q2b) score++;
                if (Q3.getCheckedRadioButtonId() == R.id.q3a) score++;
                if (Q4.getCheckedRadioButtonId() == R.id.q4a) score++;
                if (Q5.getCheckedRadioButtonId() == R.id.q5a) score++;

                if (Q1.getCheckedRadioButtonId() == -1 ||
                        Q2.getCheckedRadioButtonId() == -1 ||
                        Q3.getCheckedRadioButtonId() == -1 ||
                        Q4.getCheckedRadioButtonId() == -1 ||
                        Q5.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(MainActivity.this, "Please answer all questions!", Toast.LENGTH_SHORT).show();
                    return;
                }

                String result = "You got " + score + " out of 5 correct!";
                text.setText(result);
            }
        });
    }
}
