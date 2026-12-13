package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import ru.samsung.gamestudio.screens.ScreenGame;
import ru.samsung.gamestudio.screens.ScreenRestart;
import ru.samsung.gamestudio.screens.ScreenMenu;

public class MyGdxGame extends Game {

	public static final int SCR_WIDTH = 1280;
	public static final int SCR_HEIGHT = 720;

	public SpriteBatch batch;
	public OrthographicCamera camera;

	public ScreenGame screenGame;
	public ScreenRestart screenRestart;
	public ScreenMenu screenMenu;

	public int bestScore = 0;

	@Override
	public void create() {

		batch = new SpriteBatch();

		camera = new OrthographicCamera();
		camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

		screenGame = new ScreenGame(this);
		screenRestart = new ScreenRestart(this);
		screenMenu = new ScreenMenu(this);

		setScreen(screenMenu);
	}

	@Override
	public void dispose() {

		screenGame.dispose();
		screenRestart.dispose();
		screenMenu.dispose();

		batch.dispose();
	}
}
