package com.example.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Holds all of the Whack-a-Mole game rules: the 30 second countdown, the
 * repeating mole loop, tapping a mole for a point and ending the game.
 * The screen (GameActivity) only creates this object and starts it.
 */
public class GameLogic {

    /** How long a mole stays up before the loop pops the next one (milliseconds). */
    private final long MOLE_DISPLAY_TIME = 800;

    /** Total length of one game (milliseconds). */
    private final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;

    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;
    private boolean isGameRunning;
    private Context context;

    /**
     * @param context   the activity that owns the game screen
     * @param moleViews the nine hole ImageViews, in grid order (01 - 09)
     * @param scoreText TextView that shows the score
     * @param timerText TextView that shows the countdown
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.currentScore = 0;
        this.timeRemaining = (int) (GAME_DURATION / 1000);
        this.currentMoleIndex = -1;
        this.isGameRunning = false;

        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            final Mole mole = new Mole(i, moleViews.get(i));
            mole.getImageView().setOnClickListener(view -> onMoleTapped(mole));
            moles.add(mole);
        }

        // The mole loop: hide the previous mole, show a new one in a random hole
        // and schedule itself again. A Handler is used instead of a loop or a
        // Thread so the UI is never blocked (Appendix E, snippet 1).
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                hideMole();
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
    }

    /**
     * Resets the score and starts both the countdown and the mole loop.
     */
    public void startGame() {
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        isGameRunning = true;

        updateScoreText();
        timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));

        startTimer();
        startMoleLoop();
    }

    /**
     * Runs the 30 second countdown and finishes the game when it reaches zero
     * (Appendix E, snippet 2).
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
                isGameRunning = false;
                stopMoleLoop();

                // The game is over: the score is carried to PlayerActivity
                // (UML state diagram: "Countdown timer finishes").
                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("finalScore", currentScore);
                context.startActivity(intent);

                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        }.start();
    }

    /**
     * Stops the countdown and the mole loop, for example when the player
     * leaves the game screen before the timer runs out.
     */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }

    /**
     * Starts the repeating mole loop.
     */
    private void startMoleLoop() {
        moleHandler.post(moleRunnable);
    }

    /**
     * Stops the repeating mole loop and clears the grid.
     */
    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    /**
     * Shows a mole in the hole with the given index.
     *
     * @param index hole to fill with a mole (0 - 8)
     */
    private void showMole(int index) {
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
    }

    /**
     * Hides the mole that is currently visible, if there is one.
     */
    private void hideMole() {
        if (currentMoleIndex < 0 || currentMoleIndex >= moles.size()) {
            return;
        }
        Mole mole = moles.get(currentMoleIndex);
        mole.setVisible(false);
        mole.getImageView().setImageResource(R.drawable.img_without_mole);
        currentMoleIndex = -1;
    }

    /**
     * Refreshes the score label.
     */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Scores a point when a visible mole is tapped and sends it back down.
     *
     * @param mole the mole that was tapped
     */
    private void onMoleTapped(Mole mole) {
        if (!isGameRunning || !mole.isVisible()) {
            return;
        }
        currentScore++;
        updateScoreText();
        hideMole();
    }
}
