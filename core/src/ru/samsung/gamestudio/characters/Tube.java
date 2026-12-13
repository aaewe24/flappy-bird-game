package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import java.util.Random;
import ru.samsung.gamestudio.MyGdxGame;

public class Tube {

    private Texture textureUpperTube;
    private Texture textureDownTube;

    private int width = 200;
    private int height = 700;

    private int gapHeight = 400;
    private int gapY;

    private int padding;

    private int x;
    private int distanceBetweenTubes;

    private int speed = 5;

    private Random random;

    private boolean isPointReceived;

    public Tube(int tubeCount, int tubeIdx) {

        random = new Random();

        isPointReceived = false;

        gapY = gapHeight / 2 + padding
                + random.nextInt(
                MyGdxGame.SCR_HEIGHT
                        - 2 * (padding + gapHeight / 2)
        );

        distanceBetweenTubes =
                (MyGdxGame.SCR_WIDTH + width) / (tubeCount - 1) + 80;

        x = distanceBetweenTubes * tubeIdx
                + MyGdxGame.SCR_WIDTH;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        if (x < -width) {
            isPointReceived = false;

            x = MyGdxGame.SCR_WIDTH + distanceBetweenTubes;

            gapY = gapHeight / 2 + padding
                    + random.nextInt(
                    MyGdxGame.SCR_HEIGHT
                            - 2 * (padding + gapHeight / 2)
            );
        }

        x -= speed;
    }

    public boolean isHit(Bird bird) {
        if (bird.getY() <= gapY - gapHeight / 2
                && bird.getX() + bird.getWidth() >= x
                && bird.getX() <= x + width) {
            return true;
        }

        if (bird.getY() + bird.getHeight()
                >= gapY + gapHeight / 2
                && bird.getX() + bird.getWidth() >= x
                && bird.getX() <= x + width) {
            return true;
        }

        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return bird.getX() > x + width && !isPointReceived;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void dispose() {
        textureUpperTube.dispose();
        textureDownTube.dispose();
    }
}
