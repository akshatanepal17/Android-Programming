package com.example.androidvolley;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class AddUserActivity extends AppCompatActivity {
    EditText etName, etEmail, etPhone;
    Button btnSaveUser;
    String userId = null;
    private String ipurl = "www.bestnepal.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_user);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        btnSaveUser = findViewById(R.id.btnSaveUser);

        // Check if we're updating an existing user
        Intent intent = getIntent();
        if (intent.hasExtra("id")) {
            userId = intent.getStringExtra("id");
            etName.setText(intent.getStringExtra("name"));
            etEmail.setText(intent.getStringExtra("email"));
            etPhone.setText(intent.getStringExtra("phone"));
            btnSaveUser.setText("Update User");
        }

        btnSaveUser.setOnClickListener(view -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                Toast.makeText(AddUserActivity.this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (userId == null) {
                addUser(name, email, phone);
            } else {
                updateUser(userId, name, email, phone);
            }
        });
    }

    // Function to add a new user
    private void addUser(String name, String email, String phone) {
        String url = "https://"+ipurl+"/volleyuser/create_user.php";

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    Toast.makeText(AddUserActivity.this, "User added successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> Toast.makeText(AddUserActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("name", name);
                params.put("email", email);
                params.put("phone", phone);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(stringRequest);
    }

    // Function to update an existing user
    private void updateUser(String id, String name, String email, String phone) {
        String url = "https://"+ipurl+"/volleyuser/update_user.php";

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    Toast.makeText(AddUserActivity.this, "User updated successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> Toast.makeText(AddUserActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", id);
                params.put("name", name);
                params.put("email", email);
                params.put("phone", phone);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(stringRequest);
    }
}
