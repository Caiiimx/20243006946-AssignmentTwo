package com.example.whackamole;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen where the 30 second Whack-a-Mole game is played.
 */
public class GameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
    }
}
