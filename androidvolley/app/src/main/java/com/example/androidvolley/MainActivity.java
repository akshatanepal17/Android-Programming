package com.example.androidvolley;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    List<User> userList;
    UserAdapter userAdapter;
    private String ipurl = "www.bestnepal.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        userList = new ArrayList<>();
        userAdapter = new UserAdapter(this, userList);
        recyclerView.setAdapter(userAdapter);

        findViewById(R.id.btnAddUser).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddUserActivity.class))
        );


        getUsers();
    }

    private void getUsers() {
        String url = "https://"+ipurl+"/volleyuser/get_users.php";

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    userList.clear();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject userObj = response.getJSONObject(i);
                            userList.add(new User(
                                    userObj.getInt("id"),
                                    userObj.getString("name"),
                                    userObj.getString("email"),
                                    userObj.getString("phone")
                            ));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    userAdapter.notifyDataSetChanged();
                },
                error -> Toast.makeText(MainActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getUsers(); // Reload the data when returning to MainActivity
    }
}