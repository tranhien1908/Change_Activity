package com.example.chuyen_activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    ImageButton btnSetting, btnBack;
    TextView txtProfileName, txtEmail, txtPhone, txtSkype, txtWeb;
    ImageView imgAvatar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Ánh xạ view
        btnSetting = findViewById(R.id.btnSetting);
        btnBack = findViewById(R.id.btnBack);
        txtProfileName = findViewById(R.id.txtProfileName);
        txtEmail = findViewById(R.id.txtEmail);
        txtPhone = findViewById(R.id.txtPhone);
        txtSkype = findViewById(R.id.txtSkype);
        txtWeb = findViewById(R.id.txtWeb);
        imgAvatar = findViewById(R.id.imgAvatar);

        // Lấy username từ Intent
        String username = getIntent().getStringExtra("username");
        if (username != null && !username.isEmpty()) {
            txtProfileName.setText(username);
            txtEmail.setText("✉️  Email: " + username.toLowerCase() + "@gmail.com");
        }

        // Nút Setting -> quay lại Login
        btnSetting.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        // Nút Back -> giống nút Setting (quay lại Login)
        btnBack.setOnClickListener(v -> {
            onBackPressed();
        });
    }

    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        // Quay lại màn hình Login
        Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
