package com.KlickKlackToe;

import com.KlickKlackToe.Menus.InitiLoad;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.assets.AssetManager;

import java.util.HashMap;
import java.util.Map;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
    public SpriteBatch batch;
    public FitViewport viewport;
    public AssetManager manager;

    public boolean SFX = true;
    public boolean Music = true;

    public Map<String, String> savefile = new HashMap<>();

    @Override
    public void create() {
        batch = new SpriteBatch();
        viewport = new FitViewport(16, 9);
        manager = new AssetManager();

        this.setScreen(new InitiLoad(this));
    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
