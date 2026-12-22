package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Screen shown when the countdown finishes: displays the score, asks for a
 * name and an avatar colour and stores the result on the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    /** Avatar drawables in the same order as the radio buttons (Grey .. Pink). */
    private final int[] avatarDrawables = {
            R.drawable.img_grey_mole,
            R.drawable.img_blue_mole,
            R.drawable.img_orange_mole,
            R.drawable.img_green_mole,
            R.drawable.img_purple_mole,
            R.drawable.img_pink_mole
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();

        // The score of the game that just finished
        finalScore = getIntent().getIntExtra("finalScore", 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
    }

    /**
     * Called when the "Submit" button is tapped: builds the player from the
     * name and avatar colour that were entered and adds it to the leaderboard.
     * The method name matches android:onClick in the PlayerActivity layout.
     *
     * @param view the button that was tapped
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, R.string.error_name_required, Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = rg_avatar.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, R.string.error_avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        // The radio buttons are declared in the same order as avatarDrawables
        int avatarIndex = rg_avatar.indexOfChild(findViewById(checkedId));
        Drawable avatar = ContextCompat.getDrawable(this, avatarDrawables[avatarIndex]);

        Player player = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
    }

    /**
     * Same as {@link #onclickSubmit(View)}; the name is spelled "onlickSubmit"
     * in the UML class diagram, so both spellings are kept working.
     *
     * @param view the button that was tapped
     */
    public void onlickSubmit(View view) {
        onclickSubmit(view);
    }
}
