package com.example.ceylotrip;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailsActivity extends AppCompatActivity {

    ImageView ivDetailImage;
    TextView tvDetailTitle, tvDetailDuration, tvDetailPrice;
    Button btnBookNow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        ivDetailImage = findViewById(R.id.ivDetailImage);
        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailDuration = findViewById(R.id.tvDetailDuration);
        tvDetailPrice = findViewById(R.id.tvDetailPrice);
        btnBookNow = findViewById(R.id.btnBookNow);

        String title = getIntent().getStringExtra("title");
        String duration = getIntent().getStringExtra("duration");
        String price = getIntent().getStringExtra("price");
        String imageUrl = getIntent().getStringExtra("imageUrl");

        if (title != null) {
            tvDetailTitle.setText(title);
            tvDetailDuration.setText(duration);
            tvDetailPrice.setText("Rs. " + price + " per person");

            Glide.with(this)
                    .load(imageUrl)
                    .into(ivDetailImage);
        }

        btnBookNow.setOnClickListener(v -> {
            Intent intent = new Intent(DetailsActivity.this, BookingActivity.class);
            intent.putExtra("packageName", title);
            intent.putExtra("packagePrice", price);
            startActivity(intent);
        });
    }
}