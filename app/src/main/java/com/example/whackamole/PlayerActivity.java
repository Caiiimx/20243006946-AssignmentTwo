package com.example.whackamole;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen where the player enters a name and picks an avatar colour
 * before the score is added to the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
    }
}
