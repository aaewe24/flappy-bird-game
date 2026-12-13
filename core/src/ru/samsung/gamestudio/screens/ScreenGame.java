package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.characters.Bird;
import ru.samsung.gamestudio.characters.Tube;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;

public class ScreenGame implements Screen {

    MyGdxGame myGdxGame;

    Bird bird;

    private int tubeCount = 3;
    private Tube[] tubes;

    private boolean isGameOver;

    private int gamePoints;

    PointCounter pointCounter;

    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;

    MovingBackground background;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        bird = new Bird(
                0,
                MyGdxGame.SCR_HEIGHT / 2,
                10,
                180,
                144
        );

        initTubes();

        pointCounter = new PointCounter(
                MyGdxGame.SCR_WIDTH - pointCounterMarginRight,
                MyGdxGame.SCR_HEIGHT - pointCounterMarginTop
        );

        background = new MovingBackground("backgrounds/game_bg.png");
    }

    private void initTubes() {
        tubes = new Tube[tubeCount];

        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }

    @Override
    public void show() {
        gamePoints = 0;
        isGameOver = false;
        bird.setY(MyGdxGame.SCR_HEIGHT / 2);
        initTubes();
    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {
            bird.onClick();
        }

        background.move();

        bird.fly(delta);

        if (!bird.isInField()) {
            System.out.println("not in field");
            isGameOver = true;
        }

        for (Tube tube : tubes) {
            tube.move();

            if (tube.isHit(bird)) {
                System.out.println("hit");
                isGameOver = true;
            } else if (!isGameOver && tube.needAddPoint(bird)) {
                gamePoints += 1;
                tube.setPointReceived();
                System.out.println(gamePoints);
            }
        }

        if (isGameOver) {

            if (gamePoints > myGdxGame.bestScore) {
                myGdxGame.bestScore = gamePoints;
            }

            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
        }

        ScreenUtils.clear(1, 0, 0, 1);

        myGdxGame.camera.update();

        myGdxGame.batch.setProjectionMatrix(
                myGdxGame.camera.combined
        );

        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);

        bird.draw(myGdxGame.batch);

        for (Tube tube : tubes) {
            tube.draw(myGdxGame.batch);
        }

        pointCounter.draw(
                myGdxGame.batch,
                gamePoints,
                myGdxGame.bestScore
        );

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        bird.dispose();

        for (Tube tube : tubes) {
            tube.dispose();
        }

        background.dispose();
        pointCounter.dispose();
    }
}
