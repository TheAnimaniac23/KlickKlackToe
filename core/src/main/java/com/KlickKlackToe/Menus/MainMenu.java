package com.KlickKlackToe.Menus;

import com.KlickKlackToe.Main;
import com.KlickKlackToe.Menus.Gamemodes.GameBase;
import com.badlogic.gdx.Game;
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

public class MainMenu implements Screen {

    final Main game;

    private Texture backdrop;
    private Texture version;
    private TextureAtlas atlas;

    private Sprite playCPU;
    private Sprite playLocal;
    private Sprite playPuzzles;
    private Sprite discord;
    private Sprite info;
    private Sprite SFX;
    private Sprite music;

    private Rectangle pCPURect;
    private Rectangle pLocalRect;
    private Rectangle pPuzzlesRect;
    private Rectangle discordRect;
    private Rectangle infoRect;
    private Rectangle SFXRect;
    private Rectangle musicRect;
    private Rectangle mouseRect;

    public MainMenu(final Main game) {
        this.game = game;

        backdrop = game.manager.get("Menus/MainBack.png", Texture.class);
        atlas = game.manager.get("Buttons/MainMenu.atlas", TextureAtlas.class);
        version = game.manager.get("Misc/Version.png", Texture.class);

        playCPU = new Sprite(atlas.findRegion("PlayCPUR"));
        playCPU.setSize(2.5f, 0.71875f);
        playCPU.setPosition(6.75f, 4.34375f);

        playLocal = new Sprite(atlas.findRegion("PlayLocalR"));
        playLocal.setSize(2.5f, 0.71875f);
        playLocal.setPosition(6.75f, 3.59375f);

        playPuzzles = new Sprite(atlas.findRegion("PlayPuzzlesR"));
        playPuzzles.setSize(2.5f, 0.71875f);
        playPuzzles.setPosition(6.75f, 2.84375f);

        if (game.Music) {
            music = new Sprite(atlas.findRegion("MusicR"));
        } else {
            music = new Sprite(atlas.findRegion("MusicDR"));
        }
        if (game.SFX) {
            SFX = new Sprite(atlas.findRegion("SFXR"));
        } else {
            SFX = new Sprite(atlas.findRegion("SFXDR"));
        }
        discord = new Sprite(atlas.findRegion("DiscordR"));
        info = new Sprite(atlas.findRegion("InfoR"));

        music.setSize(0.75f, 0.71875f);
        SFX.setSize(0.75f, 0.71875f);
        discord.setSize(0.75f, 0.71875f);
        info.setSize(0.75f, 0.71875f);

        music.setPosition(6.40625f, 0.875f);
        SFX.setPosition(7.21885f, 0.875f);
        info.setPosition(8.03125f, 0.875f);
        discord.setPosition(8.84375f, 0.875f);

        pCPURect = new Rectangle();
        pCPURect.set(playCPU.getX(), playCPU.getY(), playCPU.getWidth(), playCPU.getHeight());

        pLocalRect = new Rectangle();
        pLocalRect.set(playLocal.getX(), playLocal.getY(), playLocal.getWidth(), playLocal.getHeight());

        pPuzzlesRect = new Rectangle();
        pPuzzlesRect.set(playPuzzles.getX(), playPuzzles.getY(), playPuzzles.getWidth(), playPuzzles.getHeight());

        musicRect = new Rectangle();
        SFXRect = new Rectangle();
        discordRect = new Rectangle();
        infoRect = new Rectangle();

        musicRect.set(music.getX(), music.getY(), music.getWidth(), music.getHeight());
        SFXRect.set(SFX.getX(), SFX.getY(), SFX.getWidth(), SFX.getHeight());
        discordRect.set(discord.getX(), discord.getY(), discord.getWidth(), discord.getHeight());
        infoRect.set(info.getX(), info.getY(), info.getWidth(), info.getHeight());

        mouseRect = new Rectangle();
        mouseRect.set(0, 0, 0.001f, 0.001f);

        Gdx.input.setInputProcessor( new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if (button == Input.Buttons.LEFT) {
                    if (pCPURect.overlaps(mouseRect)) {
                        playCPU.setRegion(atlas.findRegion("PlayCPUD"));
                    } else if (pLocalRect.overlaps(mouseRect)) {
                        playLocal.setRegion(atlas.findRegion("PlayLocalD"));
                    } else if (pPuzzlesRect.overlaps(mouseRect)) {
                        playPuzzles.setRegion(atlas.findRegion("PlayPuzzlesD"));
                    } else if (SFXRect.overlaps(mouseRect)) {
                        if (game.SFX) {
                            SFX.setRegion(atlas.findRegion("SFXD"));
                        } else if (!game.SFX) {
                            SFX.setRegion(atlas.findRegion("SFXDD"));
                        }
                    } else if (musicRect.overlaps(mouseRect)) {
                        if (game.Music) {
                            music.setRegion(atlas.findRegion("MusicD"));
                        } else if (!game.Music) {
                            music.setRegion(atlas.findRegion("MusicDD"));
                        }
                    } else if (infoRect.overlaps(mouseRect)) {
                        info.setRegion(atlas.findRegion("InfoD"));
                    } else if (discordRect.overlaps(mouseRect)) {
                        discord.setRegion(atlas.findRegion("DiscordD"));
                    }
                }

                return true;
            }

            @Override
            public boolean touchUp(int x, int y, int pointer, int button) {
                if (button == Input.Buttons.LEFT) {
                    if (pCPURect.overlaps(mouseRect)) {
                        playCPU.setRegion(atlas.findRegion("PlayCPUR"));
                        // do nothing. eventually set screen to CPU difficulty menu.
                    } else if (pLocalRect.overlaps(mouseRect)) {
                        playLocal.setRegion(atlas.findRegion("PlayLocalR"));
                        game.setScreen(new GameBase(game, false));
                    } else if (pPuzzlesRect.overlaps(mouseRect)) {
                        playPuzzles.setRegion(atlas.findRegion("PlayPuzzlesR"));
                        // do nothing. eventually set screen to Puzzles select menu.
                    } else if (SFXRect.overlaps(mouseRect)) {
                        if (game.SFX) {
                            game.SFX = false;
                            SFX.setRegion(atlas.findRegion("SFXDR"));
                        } else if (!game.SFX) {
                            game.SFX = true;
                            SFX.setRegion(atlas.findRegion("SFXR"));
                        }
                    } else if (musicRect.overlaps(mouseRect)) {
                        if (game.Music) {
                            music.setRegion(atlas.findRegion("MusicDR"));
                            game.Music = false;
                        } else if (!game.Music) {
                            music.setRegion(atlas.findRegion("MusicR"));
                            game.Music = true;
                        }
                    } else if (infoRect.overlaps(mouseRect)) {
                        info.setRegion(atlas.findRegion("InfoR"));
                        game.setScreen(new InfoScreen(game, "main")); // opens the info screen.
                    } else if (discordRect.overlaps(mouseRect)) {
                        discord.setRegion(atlas.findRegion("DiscordR"));
                        // eventually make this open a browser webpage to a discord invite.
                    }
                }

                return true;
            }
        });
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        input();
        logic();
        draw();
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

        playCPU.draw(game.batch);
        playLocal.draw(game.batch);
        playPuzzles.draw(game.batch);
        info.draw(game.batch);
        discord.draw(game.batch);
        SFX.draw(game.batch);
        music.draw(game.batch);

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
        atlas.dispose();
    }
}
