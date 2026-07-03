 package com.example.lab_037;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Note note1 = new Note();
        Note note2 = new Note();
        User user1 = new User();
        User user2 = new User();

        note1.title = "Lab3";
        note1.content = "design diagram,create class and object";
        note1.createdData = "3 july 2026";
        note1.getSummary();

        note2.title = "Share to github";

        user1.username = "marisa";
        user1.email = "marisa.t68@psru.ac.th";
        user1.password = "123456";
        user1.login();

        user2.username = "maprang";
        user2.email = "marisa.t68@psru.ac.th";
        user2.password = "123654";
        user2.login();

    }
}