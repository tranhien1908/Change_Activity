package com.example.chuyen_activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText txtUser, txtPass;
    Button btnLogin;
    private final String VALID_USERNAME = "tranhien";
    private final String VALID_PASSWORD = "123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        txtUser = findViewById(R.id.txtUser);
        txtPass = findViewById(R.id.txtPass);
        btnLogin = findViewById(R.id.btnLogin);

        // Xử lý khi bấm LOGIN
        btnLogin.setOnClickListener(v -> {
            String username = txtUser.getText().toString().trim();
            String password = txtPass.getText().toString().trim();

            // Kiểm tra trống
            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Kiểm tra đúng tài khoản hay không
            if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
                // Nếu đúng → chuyển sang ProfileActivity
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
                finish(); // đóng LoginActivity
            } else {
                // Nếu sai → báo lỗi
                Toast.makeText(this, "Invalid username or password!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
