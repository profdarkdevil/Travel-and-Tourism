package com.example.ceylotrip;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class ExploreActivity extends AppCompatActivity {

    RecyclerView rvExplore;
    EditText etExploreSearch;
    PackageAdapter adapter;
    List<PackageModel> exploreList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        etExploreSearch = findViewById(R.id.etExploreSearch);
        rvExplore = findViewById(R.id.rvExplore);
        rvExplore.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

        exploreList = new ArrayList<>();

        exploreList.add(new PackageModel("Sigiriya", "Ancient Rock Fortress", "4,500", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQr9Jkoh0aG9R_CPNWRXM7TT768lnucDvR3hAPHSOl8qg&s=10", "Heritage"));
        exploreList.add(new PackageModel("Ella", "Beautiful Hill Station", "3,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRNe5EkHvxo3JMuf4POMUxVj2_Jpv_tI6VVdnO96uju5Q&s=10", "Hiking"));
        exploreList.add(new PackageModel("Mirissa", "Whale Watching & Beach", "5,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcShgyRi0_9WKqYZQf9E9dAK3FZ1TGWplruYFpZBIf96kA&s=10", "Beaches"));

        adapter = new PackageAdapter(this, exploreList);
        rvExplore.setAdapter(adapter);

        etExploreSearch.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            public void afterTextChanged(Editable s) {
                List<PackageModel> filtered = new ArrayList<>();
                for (PackageModel p : exploreList) {
                    if (p.getTitle().toLowerCase().contains(s.toString().toLowerCase())) {
                        filtered.add(p);
                    }
                }
                adapter = new PackageAdapter(ExploreActivity.this, filtered);
                rvExplore.setAdapter(adapter);
            }
        });

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigationExplore); // XML එකේ ID එක මෙහෙම තියෙනවද බලන්න
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.nav_explore);
            bottomNavigation.setOnItemSelectedListener(item -> {
                int id = item.getItemId();
                if (id == R.id.nav_home) { startActivity(new Intent(this, HomeActivity.class)); finish(); return true; }
                if (id == R.id.nav_bookings) { startActivity(new Intent(this, MyBookingsActivity.class)); finish(); return true; }
                if (id == R.id.nav_profile) { startActivity(new Intent(this, ProfileActivity.class)); finish(); return true; }
                return false;
            });
        }
    }
}