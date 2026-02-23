package com.KlickKlackToe.Menus;

import com.KlickKlackToe.Main;
import com.KlickKlackToe.Menus.Gamemodes.GameBase;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.Objects;

public class InfoScreen implements Screen {

    final Main game;
    final String prevScr;

    private Texture backdrop;
    private Texture version;
    private TextureAtlas atlas;

    private Sprite esc;

    private Rectangle escRect;
    private Rectangle mouseRect;

    public InfoScreen(final Main game, String prevScr) {
        this.game = game;
        this.prevScr = prevScr;

        backdrop = game.manager.get("Menus/InfoBack.png", Texture.class);
        version = game.manager.get("Misc/Version.png", Texture.class);
        atlas = game.manager.get("Buttons/InfoMenu.atlas", TextureAtlas.class);

        esc = new Sprite(atlas.findRegion("EscapeR"));
        esc.setPosition(7.625f, 0.875f);
        esc.setSize(0.75f, 0.71875f);

        escRect = new Rectangle();
        escRect.set(esc.getX(), esc.getY(), esc.getWidth(), esc.getHeight());

        mouseRect = new Rectangle();
        mouseRect.set(0.0f, 0.0f, 0.001f, 0.001f);

        Gdx.input.setInputProcessor( new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if (button == Input.Buttons.LEFT && escRect.overlaps(mouseRect)) {
                    esc.setRegion(atlas.findRegion("EscapeD"));
                }

                return true;
            }

            @Override
            public boolean touchUp(int x, int y, int pointer, int button) {
                if (button == Input.Buttons.LEFT && escRect.overlaps(mouseRect)) {
                    esc.setRegion(atlas.findRegion("EscapeR"));
                    if (Objects.equals(prevScr, "main")) {
                        game.setScreen(new MainMenu(game));
                    } else if (Objects.equals(prevScr, "vCPU")) {
                        // eventually, will load save file and move player back to vCPU game they're in
                    } else if (Objects.equals(prevScr, "puzzles")) {
                        // eventually, will load save file and move player back to Puzzle game they're in
                    } else if (Objects.equals(prevScr, "local")) {
                        game.setScreen(new GameBase(game, true));
                    }
                }

                return true;
            }
        });
    }

    @Override
    public void show() {

    }

    private void input() {
        Vector3 mousePos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
        Vector3 mouseGamePos = game.viewport.unproject(mousePos);
        float mouseX = mouseGamePos.x;
        float mouseY = mouseGamePos.y;

        mouseRect.setPosition(mouseX, mouseY);
    }

    private void logic() {
        // do nothing.
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);

        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        game.batch.begin();

        game.batch.draw(backdrop, 0.0f, 0.0f, 16.0f, 9.0f);
        game.batch.draw(version, 0.0f, 0.0f, 16.0f, 0.40625f);

        esc.draw(game.batch);

        game.batch.end();
    }

    @Override
    public void render(float delta) {
        input();
        logic();
        draw();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        backdrop.dispose();
        atlas.dispose();
    }
}
