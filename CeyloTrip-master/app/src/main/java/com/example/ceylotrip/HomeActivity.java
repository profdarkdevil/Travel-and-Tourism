package com.example.ceylotrip;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    PackageAdapter adapter;
    List<PackageModel> fullPackageList;
    ImageView ivHeroBanner;
    EditText etSearch;
    TextView tvWelcomeMessage;

    FirebaseAuth fAuth;
    FirebaseFirestore fStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        fAuth = FirebaseAuth.getInstance();
        fStore = FirebaseFirestore.getInstance();

        ivHeroBanner = findViewById(R.id.ivHeroBanner);
        recyclerView = findViewById(R.id.recyclerViewPackages);
        etSearch = findViewById(R.id.etSearch);
        tvWelcomeMessage = findViewById(R.id.tvWelcomeMessage);

        fetchAndSetUserName();

        Glide.with(this).load("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTBl3dxAqP0RNC78PqqhpuEtrj8KpAnnZK2Vawhs0it5Q&s=10").centerCrop().into(ivHeroBanner);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

        fullPackageList = new ArrayList<>();

        // 1. Galle (Lighthouse/Fort)
        fullPackageList.add(new PackageModel("Galle Heritage & Sea", "2 Days / 1 Night", "18,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQGAw1EF0xVCUxW9WrbTWV8Y3AstgJENcXNW33-mdCvwA&s=10", "Heritage"));

        // 2. Matara/South Coast (Beach swing/Sea)
        fullPackageList.add(new PackageModel("Matara South Coast", "2 Days / 1 Night", "15,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT0X6Q7TjkjfR-_mcbpFf6cTdMm1HvErAMYKiksvmJe2A&s=10", "Beaches"));

        // 3. Nuwara Eliya Hill (Tea Estates/Hills)
        fullPackageList.add(new PackageModel("Nuwara Eliya Hill", "3 Days / 2 Nights", "22,000", "data:image/jpeg;base64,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", "Hiking"));

        // 4. Sigiriya Fortress (Sigiriya Rock)
        fullPackageList.add(new PackageModel("Sigiriya Fortress", "1 Day", "25,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQr9Jkoh0aG9R_CPNWRXM7TT768lnucDvR3hAPHSOl8qg&s=10", "Heritage"));

        // 5. Ella Nature Trail (Nine Arch Bridge)
        fullPackageList.add(new PackageModel("Ella Nature Trail", "2 Days / 1 Night", "20,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRNe5EkHvxo3JMuf4POMUxVj2_Jpv_tI6VVdnO96uju5Q&s=10", "Hiking"));

        // 6. Mirissa Whale Watching (Whale in the ocean)
        fullPackageList.add(new PackageModel("Mirissa Whale Watching", "1 Day", "28,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcShgyRi0_9WKqYZQf9E9dAK3FZ1TGWplruYFpZBIf96kA&s=10", "Wildlife"));

        // 7. Yala Safari (Elephant in the wild)
        fullPackageList.add(new PackageModel("Yala Safari", "2 Days / 1 Night", "35,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSA3vaFxF1Ut2rxI5dn2HHU85n_t5ZHPuJt0aIP6SdEow&s=10", "Wildlife"));

        // 8. Trincomalee Beach (Beautiful East Coast Beach)
        fullPackageList.add(new PackageModel("Trincomalee Beach", "3 Days / 2 Nights", "19,000", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSo9tAOgnxiuAEBPL6V2uqV2Pib3yMKiuCJn5vdH8_K_g&s=10", "Beaches"));

        adapter = new PackageAdapter(this, fullPackageList);
        recyclerView.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) { filterSearch(s.toString()); }
        });

        findViewById(R.id.btnCatBeaches).setOnClickListener(v -> filterCategory("Beaches"));
        findViewById(R.id.btnCatWildlife).setOnClickListener(v -> filterCategory("Wildlife"));
        findViewById(R.id.btnCatHeritage).setOnClickListener(v -> filterCategory("Heritage"));
        findViewById(R.id.btnCatHiking).setOnClickListener(v -> filterCategory("Hiking"));

        com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_bookings) { startActivity(new Intent(this, MyBookingsActivity.class)); return true; }
            else if (itemId == R.id.nav_profile) { startActivity(new Intent(this, ProfileActivity.class)); return true; }
            else if (itemId == R.id.nav_explore) { startActivity(new Intent(this, ExploreActivity.class)); finish(); return true; }
            return false;
        });
    }

    private void fetchAndSetUserName() {
        FirebaseUser currentUser = fAuth.getCurrentUser();
        if (currentUser != null) {
            String userID = currentUser.getUid();

            fStore.collection("Users").document(userID).get().addOnSuccessListener(documentSnapshot -> {
                if (documentSnapshot.exists()) {
                    String name = documentSnapshot.getString("name");
                    if (name == null || name.isEmpty()) {
                        name = documentSnapshot.getString("fullName");
                    }

                    if (name != null && !name.isEmpty()) {
                        tvWelcomeMessage.setText("Hello, " + name + "!\nWhere to next?");
                    } else {
                        checkAuthDisplayName(currentUser);
                    }
                } else {
                    checkAuthDisplayName(currentUser);
                }
            }).addOnFailureListener(e -> checkAuthDisplayName(currentUser));
        }
    }

    private void checkAuthDisplayName(FirebaseUser user) {
        String displayName = user.getDisplayName();
        if (displayName != null && !displayName.isEmpty()) {
            tvWelcomeMessage.setText("Hello, " + displayName + "!\nWhere to next?");
        } else {
            setDefaultName(user);
        }
    }

    private void setDefaultName(FirebaseUser user) {
        String email = user.getEmail();
        if (email != null) {
            String emailName = email.split("@")[0];
            tvWelcomeMessage.setText("Hello, " + emailName + "!\nWhere to next?");
        }
    }

    private void filterSearch(String text) {
        List<PackageModel> filteredList = new ArrayList<>();
        for (PackageModel item : fullPackageList) {
            if (item.getTitle().toLowerCase().contains(text.toLowerCase())) filteredList.add(item);
        }
        adapter = new PackageAdapter(this, filteredList);
        recyclerView.setAdapter(adapter);
    }

    private void filterCategory(String category) {
        List<PackageModel> filteredList = new ArrayList<>();
        for (PackageModel item : fullPackageList) {
            if (item.getCategory().equals(category)) filteredList.add(item);
        }
        if (filteredList.isEmpty()) Toast.makeText(this, "No packages found in " + category, Toast.LENGTH_SHORT).show();
        adapter = new PackageAdapter(this, filteredList);
        recyclerView.setAdapter(adapter);
    }
}