package com.example.dice;

import android.os.Bundle;
import android.view.animation.RotateAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView visibleDice;
    private TextView resultText;
    private Button rollButton;

    private final int[] diceFaces = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };

    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        visibleDice = findViewById(R.id.visibleDice);
        resultText = findViewById(R.id.resultText);
        rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int value = random.nextInt(6); // 0 to 5

        visibleDice.setImageResource(diceFaces[value]);
        resultText.setText("You rolled: " + (value + 1));

        // Rotate animation
        RotateAnimation rotate = new RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        rotate.setDuration(400);
        visibleDice.startAnimation(rotate);
    }
}
