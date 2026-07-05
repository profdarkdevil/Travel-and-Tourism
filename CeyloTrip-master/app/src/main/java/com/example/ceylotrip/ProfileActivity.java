package com.example.ceylotrip;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class ProfileActivity extends AppCompatActivity {

    TextView tvProfileName, tvProfileEmail;
    EditText etEditName, etEditEmail, etEditPassword;
    Button btnEditProfile, btnSaveProfile, btnLogout;
    LinearLayout layoutViewProfile, layoutEditProfile;
    ImageView ivProfileImage;

    FirebaseAuth fAuth;
    FirebaseFirestore fStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        fAuth = FirebaseAuth.getInstance();
        fStore = FirebaseFirestore.getInstance();

        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        etEditName = findViewById(R.id.etEditName);
        etEditEmail = findViewById(R.id.etEditEmail);
        etEditPassword = findViewById(R.id.etEditPassword);
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnLogout = findViewById(R.id.btnLogout);
        layoutViewProfile = findViewById(R.id.layoutViewProfile);
        layoutEditProfile = findViewById(R.id.layoutEditProfile);
        ivProfileImage = findViewById(R.id.ivProfileImage);

        loadUserProfile();

        btnEditProfile.setOnClickListener(v -> {
            layoutViewProfile.setVisibility(View.GONE);
            layoutEditProfile.setVisibility(View.VISIBLE);
            etEditName.setText(tvProfileName.getText().toString());
            etEditEmail.setText(tvProfileEmail.getText().toString());
            etEditPassword.setText("");
        });

        btnSaveProfile.setOnClickListener(v -> saveUserProfile());

        btnLogout.setOnClickListener(v -> {
            fAuth.signOut();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigationProfile);
        bottomNavigation.setSelectedItemId(R.id.nav_profile);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                finish();
                return true;
            }
            if (id == R.id.nav_explore) {
                startActivity(new Intent(this, ExploreActivity.class));
                finish();
                return true;
            }
            if (id == R.id.nav_bookings) {
                startActivity(new Intent(this, MyBookingsActivity.class));
                finish();
                return true;
            }
            return false;
        });
    }

    private void loadUserProfile() {
        FirebaseUser user = fAuth.getCurrentUser();
        if (user != null) {
            String email = user.getEmail();
            tvProfileEmail.setText(email);

            String displayName = user.getDisplayName();
            if (displayName != null && !displayName.isEmpty()) {
                tvProfileName.setText(displayName);
            } else {
                String userID = user.getUid();
                fStore.collection("Users").document(userID).get().addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        String name = documentSnapshot.getString("name");
                        if (name == null || name.isEmpty()) {
                            name = documentSnapshot.getString("fullName");
                        }
                        if (name != null && !name.isEmpty()) {
                            tvProfileName.setText(name);
                        } else {
                            tvProfileName.setText(email != null ? email.split("@")[0] : "User");
                        }
                    } else {
                        tvProfileName.setText(email != null ? email.split("@")[0] : "User");
                    }
                }).addOnFailureListener(e -> tvProfileName.setText(email != null ? email.split("@")[0] : "User"));
            }
        }
    }

    private void saveUserProfile() {
        FirebaseUser user = fAuth.getCurrentUser();
        if (user == null) return;

        String newName = etEditName.getText().toString().trim();
        String newEmail = etEditEmail.getText().toString().trim();
        String newPassword = etEditPassword.getText().toString().trim();

        if (newName.isEmpty() || newEmail.isEmpty()) {
            Toast.makeText(this, "Name and Email cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        String userID = user.getUid();
        Map<String, Object> updates = new HashMap<>();
        updates.put("name", newName);
        updates.put("fullName", newName);

        fStore.collection("Users").document(userID).update(updates).addOnSuccessListener(aVoid -> {
            UserProfileChangeRequest profileUpdates = new UserProfileChangeRequest.Builder()
                    .setDisplayName(newName)
                    .build();
            user.updateProfile(profileUpdates);
            tvProfileName.setText(newName);
        });

        if (!newEmail.equals(user.getEmail())) {
            user.updateEmail(newEmail).addOnSuccessListener(aVoid -> {
                tvProfileEmail.setText(newEmail);
            }).addOnFailureListener(e -> {
                Toast.makeText(this, "Email update failed. Try logging in again.", Toast.LENGTH_SHORT).show();
            });
        }

        if (!newPassword.isEmpty()) {
            user.updatePassword(newPassword).addOnSuccessListener(aVoid -> {
                Toast.makeText(this, "Password Updated", Toast.LENGTH_SHORT).show();
            }).addOnFailureListener(e -> {
                Toast.makeText(this, "Password update failed. Try logging in again.", Toast.LENGTH_SHORT).show();
            });
        }

        layoutEditProfile.setVisibility(View.GONE);
        layoutViewProfile.setVisibility(View.VISIBLE);
        Toast.makeText(this, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show();
    }
}