package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Singleton (design pattern) that keeps the five highest scores.
 * Every screen talks to the same instance through {@link #getInstance()}.
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private ArrayList<Player> leaderboard;
    private final int MAX_LEADERBOARD_SIZE = 5;

    /** Private constructor: the leaderboard can only be created by getInstance(). */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * @return the one and only leaderboard instance
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player to the leaderboard, keeps it sorted from highest to
     * lowest score and throws away everything below the top five.
     *
     * @param newPlayer the result of the game that just finished
     */
    public void updateLeaderboard(Player newPlayer) {
        if (newPlayer == null) {
            return;
        }

        leaderboard.add(newPlayer);
        Collections.sort(leaderboard,
                (first, second) -> Integer.compare(second.getPlayerScore(), first.getPlayerScore()));

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * @return the top scores, highest first
     */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
