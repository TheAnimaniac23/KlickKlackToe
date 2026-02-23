package com.KlickKlackToe.Menus;

import com.KlickKlackToe.Main;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.TextureArray;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.ScreenUtils;
import com.KlickKlackToe.Menus.MainMenu;

public class InitiLoad implements Screen {

    final Main game;

    private Texture backdrop;
    private Texture loadBar;
    private Texture loadBarOver;

    private Sprite loadBarSprite;
    private Sprite loadBarOverSprite;

    public InitiLoad(final Main game) {
        this.game = game;

        loadBarSprite = new Sprite();
        loadBarSprite.setPosition(3.9372f, 4.05f);
        loadBarSprite.setSize(0.0f, 0.6875f);

        loadBarOverSprite = new Sprite();
        loadBarOverSprite.setPosition(3.6875f, 3.654f);
        loadBarOverSprite.setSize(8.625f, 1.3125f);

        //make the list of assets to be loaded. OPTIMIZED, TEXTURE ATLASES
        game.manager.load("Menus/LoadBack.png", Texture.class);
        game.manager.load("Menus/LoadBar/LoadBarBott.png", Texture.class);
        game.manager.load("Menus/LoadBar/LoadBarTop.png", Texture.class);
        game.manager.load("Menus/DifficultyBack.png", Texture.class);
        game.manager.load("Menus/GameBack.png", Texture.class);
        game.manager.load("Menus/InfoBack.png", Texture.class);
        game.manager.load("Menus/LevelBack.png", Texture.class);
        game.manager.load("Menus/MainBack.png", Texture.class);
        game.manager.load("Misc/BlueActive.png", Texture.class);
        game.manager.load("Misc/BlueHighlight.png", Texture.class);
        game.manager.load("Misc/BlueHighlightLarge.png", Texture.class);
        game.manager.load("Misc/BlueIdle.png", Texture.class);
        game.manager.load("Misc/RedActive.png", Texture.class);
        game.manager.load("Misc/RedHighlight.png", Texture.class);
        game.manager.load("Misc/RedHighlightLarge.png", Texture.class);
        game.manager.load("Misc/RedIdle.png", Texture.class);
        game.manager.load("Misc/InvalidKeyError.png", Texture.class);
        game.manager.load("Misc/Version.png", Texture.class);
        game.manager.load("Buttons/GameMenu_Depressed.atlas", TextureAtlas.class);
        game.manager.load("Buttons/GameMenu_Raised.atlas", TextureAtlas.class);
        game.manager.load("Buttons/InfoMenu.atlas", TextureAtlas.class);
        game.manager.load("Buttons/LevelMenu_Depressed.atlas", TextureAtlas.class);
        game.manager.load("Buttons/LevelMenu_Raised.atlas", TextureAtlas.class);
        game.manager.load("Buttons/MainMenu.atlas", TextureAtlas.class);
        game.manager.load("Misc/ScoreNumber.atlas", TextureAtlas.class);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        if (game.manager.update()) {
            game.setScreen(new MainMenu(game));
        }

        if(game.manager.isLoaded("Menus/LoadBack.png")) {
            backdrop = game.manager.get("Menus/LoadBack.png");
        }
        float progress = game.manager.getProgress();
        logic(progress);
        draw();
    }

    public void logic(float progress) {
        if (game.manager.isLoaded("Menus/LoadBar/LoadBarBott.png")) {
            loadBar = game.manager.get("Menus/LoadBar/LoadBarBott.png");
        }
        if (game.manager.isLoaded("Menus/LoadBar/LoadBarTop.png")) {
            loadBarOver = game.manager.get("Menus/LoadBar/LoadBarTop.png");
        }

        // over: 6.825f * 1.3125f, under: 8.125f * 0.6875f
        float width = 8.125f*progress;

        if (loadBar != null) {
            loadBarSprite.setRegion(loadBar);
        }
        if (loadBarOver != null) {
            loadBarOverSprite.setRegion(loadBarOver);
        }

        loadBarSprite.setSize(width, 0.6875f);
    }

    public void draw() {
        ScreenUtils.clear(Color.BLACK);

        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        game.batch.begin();

        if (backdrop != null) {
            game.batch.draw(backdrop, 0.0f, 0.0f, 16.0f, 9.0f);
        }

        if (loadBar != null) {
            loadBarSprite.draw(game.batch);
        }
        if (loadBarOver != null) {
            loadBarOverSprite.draw(game.batch);
        }

        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
        game.viewport.update(width, height, true);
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
        loadBar.dispose();
        loadBarOver.dispose();
    }
}
