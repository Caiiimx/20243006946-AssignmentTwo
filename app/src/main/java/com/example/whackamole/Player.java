package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * A single leaderboard entry: who scored what, with the avatar they picked.
 */
public class Player {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    /**
     * @param name   the name entered by the player
     * @param avatar the drawable of the chosen avatar colour
     * @param score  the score reached in the game
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
