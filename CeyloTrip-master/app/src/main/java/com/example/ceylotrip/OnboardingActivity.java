package com.example.ceylotrip;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    TextView tvSkip, tvTitle, tvDescription;
    ImageView ivOnboarding;
    Button btnContinue;

    int currentScreen = 0;

    String[] titles = {
            "Explore Sri Lanka",
            "Easy & Fast Bookings",
            "Enjoy Your Trip"
    };

    String[] descriptions = {
            "Discover the most beautiful destinations and hidden gems around the island.",
            "Book your favorite travel packages easily with just a few taps.",
            "Experience the journey of a lifetime with our trusted CeyloTrip guides."
    };

    int[] images = {
            R.drawable.img_1,
            R.drawable.img_2,
            R.drawable.img_3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        tvSkip = findViewById(R.id.tvSkip);
        tvTitle = findViewById(R.id.tvTitle);
        tvDescription = findViewById(R.id.tvDescription);
        ivOnboarding = findViewById(R.id.ivOnboarding);
        btnContinue = findViewById(R.id.btnContinue);

        updateScreen(currentScreen);

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentScreen < titles.length - 1) {
                    currentScreen++;
                    updateScreen(currentScreen);
                } else {
                    goToLogin();
                }
            }
        });

        tvSkip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goToLogin();
            }
        });
    }

    private void updateScreen(int index) {
        tvTitle.setText(titles[index]);
        tvDescription.setText(descriptions[index]);
        ivOnboarding.setImageResource(images[index]);

        if (index == titles.length - 1) {
            btnContinue.setText("Get Started");
        } else {
            btnContinue.setText("Continue");
        }
    }

    private void goToLogin() {
        Intent intent = new Intent(OnboardingActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}