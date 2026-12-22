package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Shows the five highest scores stored in the {@link Leaderboard} singleton.
 * Each of the five rows in the layout is filled from the sorted score list.
 */
public class LeaderboardActivity extends AppCompatActivity {

    /** View ids of the five fixed rows declared in activity_leaderboard.xml. */
    private final int[] avatarIds = {
            R.id.iv_leaderboard_avatar1,
            R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3,
            R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };

    private final int[] nameIds = {
            R.id.tv_leaderboard_name1,
            R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3,
            R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };

    private final int[] scoreIds = {
            R.id.tv_leaderboard_score1,
            R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3,
            R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> scores = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < nameIds.length; i++) {
            ImageView avatarView = findViewById(avatarIds[i]);
            TextView nameView = findViewById(nameIds[i]);
            TextView scoreView = findViewById(scoreIds[i]);

            if (i < scores.size()) {
                Player player = scores.get(i);
                avatarView.setImageDrawable(player.getPlayerAvatar());
                nameView.setText(getString(R.string.scored_format, player.getPlayerName()));
                scoreView.setText(String.valueOf(player.getPlayerScore()));
            } else {
                // Fewer than five games have been played so far
                avatarView.setVisibility(View.GONE);
                nameView.setText("");
                scoreView.setText("");
            }
        }
    }
}
