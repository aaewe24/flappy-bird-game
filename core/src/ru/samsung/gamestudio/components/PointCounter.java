package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class PointCounter {

    int x, y;
    BitmapFont font;

    public PointCounter(int x, int y) {
        this.x = x;
        this.y = y;

        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.WHITE);
    }

    public void draw(Batch batch, int countOfPoints, int bestScore) {

        if (bestScore > 0) {
            font.draw(batch, "Best: " + bestScore, x, y + 60);
        }

        font.draw(batch, "Count: " + countOfPoints, x, y);
    }

    public void draw(Batch batch, int countOfPoints) {
        draw(batch, countOfPoints, 0);
    }

    public void dispose() {
        font.dispose();
    }
}
