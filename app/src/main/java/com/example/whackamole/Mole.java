package com.example.whackamole;

import android.widget.ImageView;

/**
 * One mole hole of the 3x3 grid.
 * Holds the position of the hole, the view that draws it and whether a
 * mole is currently showing in it.
 */
public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    /**
     * @param index     position of the hole in the grid (0 - 8)
     * @param imageView the ImageView that displays the hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
