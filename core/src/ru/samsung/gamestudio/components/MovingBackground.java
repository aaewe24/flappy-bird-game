package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

public class MovingBackground {

    private Texture texture;

    private int texture1X, texture2X;
    private int speed = 6;

    public MovingBackground(String pathToTexture) {
        texture1X = 0;
        texture2X = SCR_WIDTH;

        texture = new Texture(pathToTexture);
    }

    public void move() {
        texture1X -= speed;
        texture2X -= speed;

        if (texture1X <= -SCR_WIDTH) {
            texture1X = texture2X + SCR_WIDTH;
        }

        if (texture2X <= -SCR_WIDTH) {
            texture2X = texture1X + SCR_WIDTH;
        }
    }

    public void draw(Batch batch) {
        batch.draw(texture, texture1X, 0, SCR_WIDTH, SCR_HEIGHT);
        batch.draw(texture, texture2X, 0, SCR_WIDTH, SCR_HEIGHT);
    }

    public void dispose() {
        texture.dispose();
    }
}
