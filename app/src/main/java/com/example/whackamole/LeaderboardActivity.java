package com.example.whackamole;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen that shows the five highest scores.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
    }
}
