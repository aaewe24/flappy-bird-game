package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.samsung.gamestudio.MyGdxGame;

public class Bird {

    private int x;
    private float y;
    private float velocityY;

    private int speed;

    private Texture[] framesArray;

    private int width;
    private int height;

    private int frameCounter;

    private final float gravity = -900f;
    private final int maxHeightOfJump = 200;

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;

        this.width = width;
        this.height = height;

        framesArray = new Texture[]{
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),
                new Texture("birdTiles/bird1.png")
        };

        frameCounter = 0;
    }

    public void fly(float delta) {
        y += velocityY * delta
                + gravity * delta * delta / 2;

        velocityY += gravity * delta;
    }

    public void draw(SpriteBatch batch) {
        int frameMultiplier = 10;

        batch.draw(
                framesArray[frameCounter / frameMultiplier],
                x,
                y,
                width,
                height
        );

        frameCounter++;

        if (frameCounter == framesArray.length * frameMultiplier) {
            frameCounter = 0;
        }
    }

    public void dispose() {
        for (Texture frame : framesArray) {
            frame.dispose();
        }
    }

    public void onClick() {
        velocityY = (float) Math.sqrt(
                -2 * gravity * maxHeightOfJump
        );
    }

    public boolean isInField() {
        if (y + height <= 0
                || y >= MyGdxGame.SCR_HEIGHT) {
            return false;
        }

        return true;
    }

    public void setY(float y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
