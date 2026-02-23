package com.KlickKlackToe.Menus.Gamemodes;

import com.KlickKlackToe.Main;
import com.KlickKlackToe.Menus.InfoScreen;
import com.KlickKlackToe.Menus.MainMenu;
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
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

public class GameBase implements Screen {

    // the game base is the core framework of the loop, then is implemented into gamemodes local, puzzles, and CPU, to make sure that i don't repeat code frequently.

    final Main game;

    private final String[][] data = {
        {"A", "Q, S, Z", "4.375f", "4.0625f", "0.75f", "0.71875f"},
        {"B", "V, H, N", "8.4375f", "3.3125f", "0.75f", "0.71875f"},
        {"C", "F, X, V", "6.8125f", "3.3175f", "0.75f", "0.71875f"},
        {"D", "E, R, S, F, X", "6.0f", "4.0675f", "0.75f", "0.71875f"},
        {"E", "3, W, R, S, D", "5.59375f", "4.8125f", "0.75f", "0.71875f"},
        {"F", "R, T, D, G, C", "6.8125f", "4.0675f", "0.75f", "0.71875f"},
        {"G", "T, Y, F, H, V", "7.625f", "4.0675f", "0.75f", "0.71875f"},
        {"H", "Y, U, G, J, B", "8.4375f", "4.0675f", "0.75f", "0.71875f"},
        {"I", "8, U, O, J, K", "9.65625f", "4.8125f", "0.75f", "0.71875f"},
        {"J", "U, I, H, K, N", "9.25f", "4.0675f", "0.75f", "0.71875f"},
        {"K", "I, O, J, L, M", "10.0625f", "4.0675f", "0.75f", "0.71875f"},
        {"L", "P, O, K, M", "10.875f", "4.0675f", "0.75f", "0.71875f"},
        {"M", "L, K, N", "10.0625f", "3.3175f", "1.21875f", "0.71875f"},
        {"N", "B, J, M", "9.25f", "3.3175f", "0.75f", "0.71875f"},
        {"O", "9, I, P, K, L", "10.46875f", "4.8125f", "0.75f", "0.71875f"},
        {"P", "0, O, L", "11.28125f", "4.8125f", "0.75f", "0.71875f"},
        {"Q", "1, W, A", "3.96875f", "4.8125f", "0.75f", "0.71875f"},
        {"R", "4, E, T, D, F", "6.40625f", "4.8125f", "0.75f", "0.71875f"},
        {"S", "W, E, A, D, Z", "5.1875f", "4.0675f", "0.75f", "0.71875f"},
        {"T", "5, R, Y, F, G", "7.21875f", "4.8125f", "0.75f", "0.71875f"},
        {"U", "7, Y, I, H, J", "8.84375f", "4.8125f", "0.75f", "0.71875f"},
        {"V", "G, C, B", "7.625f", "3.3175f", "0.75f", "0.71875f"},
        {"W", "2, Q, E, A, S", "4.78125f", "4.8125f", "0.75f", "0.71875f"},
        {"X", "Z, D, C", "6.0f", "3.3175f", "0.75f", "0.71875f"},
        {"Y", "6, T, U, G, H", "8.03125f", "4.8125f", "0.75f", "0.71875f"},
        {"Z", "A, S, X", "4.71875f", "3.3175f", "1.21875f", "0.71875f"},
        {"1", "2, Q", "3.96875f", "5.5625f", "0.75f", "0.71875f"},
        {"2", "1, 3, W", "4.78125f", "5.5625f", "0.75f", "0.71875f"},
        {"3", "2, 4, E", "5.59375f", "5.5625f", "0.75f", "0.71875f"},
        {"4", "3, 5, R", "6.40625f", "5.5625f", "0.75f", "0.71875f"},
        {"5", "4, 6, T", "7.21875f", "5.5625f", "0.75f", "0.71875f"},
        {"6", "5, 7, Y", "8.03125f", "5.5625f", "0.75f", "0.71875f"},
        {"7", "6, 8, U", "8.84375f", "5.5625f", "0.75f", "0.71875f"},
        {"8", "7, 9, I", "9.65625f", "5.5625f", "0.75f", "0.71875f"},
        {"9", "8, 0, O", "10.46875f", "5.5625f", "0.75f", "0.71875f"},
        {"0", "9, P", "11.28125f", "5.5625f", "0.75f", "0.71875f"}
    };

    private final String[] wincons = {
        "123", "234", "345", "456", "567", "678", "789", "890",
        "QWE", "WER", "ERT", "RTY", "TYU", "YUI", "UIO", "IOP",
        "ASD", "SDF", "DFG", "FGH", "GHJ", "HJK", "JKL", "ZXC",
        "XCV", "CVB", "VBN", "BNM", "1QA", "2WS", "3ED", "4RF",
        "5TG", "6YH", "7UJ", "8IK", "9OL", "0PL", "9OK", "8IJ",
        "7UH", "6YG", "5TF", "4RD", "3ES", "2WA", "QAZ", "WSZ",
        "EDX", "RFC", "TGV", "YHB", "UJN", "IKM", "OLM", "PLM",
        "OKM", "IJN", "UHB", "YGV", "TFC", "RDX", "ESX", "WAZ"
    };

    public ArrayList<String> redTiles = new ArrayList<>();
    public ArrayList<String> blueTiles = new ArrayList<>();

    private Array<KeyBase> keys;

    private Texture backdrop;
    private Texture version;
    private Texture redSpk;
    private Texture blueSpk;
    private Texture redSpkL;
    private Texture blueSpkL;
    private Texture redA;
    private Texture blueA;
    private Texture redI;
    private Texture blueI;
    private Texture invKeyT;
    private TextureAtlas atlasD;
    private TextureAtlas atlasR;

    private Sprite SFX;
    private Sprite music;
    private Sprite info;
    private Sprite discord;
    private Sprite escape;

    private Sprite sparkle;

    private Sprite blueActive;
    private Sprite redActive;
    private Sprite invKey;

    private Rectangle SFXRect;
    private Rectangle musicRect;
    private Rectangle infoRect;
    private Rectangle discordRect;
    private Rectangle escapeRect;
    private Rectangle mouseRect;

    private String bDown;

    private int turnNum = 0;
    private String activePlayer;
    private Scorekeeper blueScore;
    private Scorekeeper redScore;
    private int cooldown = 0;

    public GameBase(final Main game, boolean resumed) {
        this.game = game;

        backdrop = game.manager.get("Menus/GameBack.png", Texture.class);
        version = game.manager.get("Misc/Version.png", Texture.class);
        atlasD = game.manager.get("Buttons/GameMenu_Depressed.atlas", TextureAtlas.class);
        atlasR = game.manager.get("Buttons/GameMenu_Raised.atlas", TextureAtlas.class);

        if (game.Music) {
            music = new Sprite(atlasR.findRegion("MusicER"));
        } else {
            music = new Sprite(atlasR.findRegion("MusicDR"));
        }
        if (game.SFX) {
            SFX = new Sprite(atlasR.findRegion("SFXER"));
        } else {
            SFX = new Sprite(atlasR.findRegion("SFXDR"));
        }
        discord = new Sprite(atlasR.findRegion("DiscordR"));
        info = new Sprite(atlasR.findRegion("InfoR"));
        escape = new Sprite(atlasR.findRegion("EscapeR"));

        music.setSize(0.75f, 0.71875f);
        SFX.setSize(0.75f, 0.71875f);
        discord.setSize(0.75f, 0.71875f);
        info.setSize(0.75f, 0.71875f);
        escape.setSize(0.75f, 0.71875f);

        music.setPosition(6.8125f, 0.875f);
        SFX.setPosition(7.625f, 0.875f);
        info.setPosition(8.4375f, 0.875f);
        discord.setPosition(9.25f, 0.875f);
        escape.setPosition(6.0f, 0.875f);

        redSpk = game.manager.get("Misc/RedHighlight.png", Texture.class);
        redSpkL = game.manager.get("Misc/RedHighlightLarge.png", Texture.class);
        blueSpk = game.manager.get("Misc/BlueHighlight.png", Texture.class);
        blueSpkL = game.manager.get("Misc/BlueHighlightLarge.png", Texture.class);

        redA = game.manager.get("Misc/RedActive.png", Texture.class);
        redI = game.manager.get("Misc/RedIdle.png", Texture.class);
        blueA = game.manager.get("Misc/BlueActive.png", Texture.class);
        blueI = game.manager.get("Misc/BlueIdle.png", Texture.class);

        sparkle = new Sprite(redSpk);
        sparkle.setSize(1.125f, 1.09375f);
        sparkle.setPosition(30, 30);

        if (resumed) {
            String temp = game.savefile.get("activePlayer");
            if (Objects.equals(temp, "red")) {
                blueActive = new Sprite(blueI);
                redActive = new Sprite(redA);
            } else {
                blueActive = new Sprite(blueA);
                redActive = new Sprite(redI);
            }
        } else {
            blueActive = new Sprite(blueI);
            redActive = new Sprite(redI);
        }
        blueActive.setSize(1.53125f, 0.84375f);
        redActive.setSize(1.40625f, 0.84375f);
        blueActive.setPosition(13.15625f, 5.0625f);
        redActive.setPosition(1.34375f, 5.0625f);

        musicRect = new Rectangle();
        SFXRect = new Rectangle();
        discordRect = new Rectangle();
        infoRect = new Rectangle();
        escapeRect = new Rectangle();

        musicRect.set(music.getX(), music.getY(), music.getWidth(), music.getHeight());
        SFXRect.set(SFX.getX(), SFX.getY(), SFX.getWidth(), SFX.getHeight());
        discordRect.set(discord.getX(), discord.getY(), discord.getWidth(), discord.getHeight());
        infoRect.set(info.getX(), info.getY(), info.getWidth(), info.getHeight());
        escapeRect.set(escape.getX(), escape.getY(), escape.getWidth(), escape.getHeight());

        mouseRect = new Rectangle();
        mouseRect.set(0, 0, 0.001f, 0.001f);

        Random rand = new Random();
        boolean first = rand.nextBoolean();
        if (resumed) {
            activePlayer = game.savefile.get("ActivePlayer");
        } else {
            if (first) {
                activePlayer = "red";
            } else {
                activePlayer = "blue";
            }
        }

        if (resumed) {
            char[] temp = game.savefile.get("RedTiles").toCharArray();
            char[] temp2 = game.savefile.get("BlueTiles").toCharArray();

            for (char c : temp) {
                redTiles.add(String.valueOf(c));
            }
            for (char c : temp2) {
                blueTiles.add(String.valueOf(c));
            }
        }

        keys = new Array<>();

        for (int i = 0; i < 36; i++) {
            String[] tempA = data[i][1].split(", ");

            String owner = null;
            if (redTiles.contains(data[i][0])) {
                owner = "red";
            } else if (blueTiles.contains(data[i][0])) {
                owner = "blue";
            }

            KeyBase temp = new KeyBase(game,
                data[i][0],
                tempA,
                Float.valueOf(data[i][2]),
                Float.valueOf(data[i][3]),
                Float.valueOf(data[i][4]),
                Float.valueOf(data[i][5]),
                owner);
            keys.add(temp);
        }

        blueScore = new Scorekeeper(game, "blue", 12.9375f, 4.75f);
        redScore = new Scorekeeper(game, "red", 1.0625f, 4.75f);
        if (resumed) {
            redScore.setScore(Integer.parseInt(game.savefile.get("RedScore")));
            blueScore.setScore(Integer.parseInt(game.savefile.get("BlueScore")));
        }

        invKeyT = game.manager.get("Misc/InvalidKeyError.png", Texture.class);
        invKey = new Sprite(invKeyT);
        invKey.setPosition(100, 100);
        invKey.setSize(1.875f, 1.0f);

        Gdx.input.setInputProcessor( new InputAdapter() {
            @Override
            public boolean touchDown(int x, int y, int pointer, int button) {
                if (button == Input.Buttons.LEFT) {
                    if (SFXRect.overlaps(mouseRect)) {
                        bDown = "SFX";

                        if (game.SFX) {
                            SFX.setRegion(atlasD.findRegion("SFXED"));
                        } else if (!game.SFX) {
                            SFX.setRegion(atlasD.findRegion("SFXDD"));
                        }
                    } else if (musicRect.overlaps(mouseRect)) {
                        bDown = "Music";

                        if (game.Music) {
                            music.setRegion(atlasD.findRegion("MusicED"));
                        } else if (!game.Music) {
                            music.setRegion(atlasD.findRegion("MusicDD"));
                        }
                    } else if (infoRect.overlaps(mouseRect)) {
                        bDown = "Info";

                        info.setRegion(atlasD.findRegion("InfoD"));
                    } else if (discordRect.overlaps(mouseRect)) {
                        bDown = "Discord";

                        discord.setRegion(atlasD.findRegion("DiscordD"));
                    } else if (escapeRect.overlaps(mouseRect)) {
                        bDown = "Escape";

                        escape.setRegion(atlasD.findRegion("EscapeD"));
                    } else {
                        for (KeyBase key : keys) {
                            if (key.rect.overlaps(mouseRect)) {
                                key.pressUpdate();
                            }
                        }
                    }
                }

                return true;
            }

            @Override
            public boolean touchUp(int x, int y, int pointer, int button) {
                if (button == Input.Buttons.LEFT) {
                    bDown = null;

                    if (SFXRect.overlaps(mouseRect)) {
                        if (game.SFX) {
                            game.SFX = false;
                            SFX.setRegion(atlasR.findRegion("SFXDR"));
                        } else if (!game.SFX) {
                            game.SFX = true;
                            SFX.setRegion(atlasR.findRegion("SFXER"));
                        }
                    } else if (musicRect.overlaps(mouseRect)) {
                        if (game.Music) {
                            music.setRegion(atlasR.findRegion("MusicDR"));
                            game.Music = false;
                        } else if (!game.Music) {
                            music.setRegion(atlasR.findRegion("MusicER"));
                            game.Music = true;
                        }
                    } else if (infoRect.overlaps(mouseRect)) {
                        info.setRegion(atlasR.findRegion("InfoR"));

                        String tempR = String.join("", redTiles);
                        String tempB = String.join("", blueTiles);

                        game.savefile.put("RedTiles", tempR);
                        game.savefile.put("BlueTiles", tempB);
                        game.savefile.put("ActivePlayer", activePlayer);
                        game.savefile.put("TurnNum", Integer.toString(turnNum));
                        game.savefile.put("RedScore", Integer.toString(redScore.getScore()));
                        game.savefile.put("BlueScore", Integer.toString(blueScore.getScore()));

                        game.setScreen(new InfoScreen(game, "local")); // opens the info screen.
                    } else if (discordRect.overlaps(mouseRect)) {
                        discord.setRegion(atlasR.findRegion("DiscordR"));
                        // eventually make this open a browser webpage to a discord invite.
                    } else if (escapeRect.overlaps(mouseRect)) {
                        escape.setRegion(atlasR.findRegion("EscapeR"));
                        game.setScreen(new MainMenu(game));
                    } else {
                        for (KeyBase key : keys) {
                            if (key.getPressed()) {
                                boolean status = key.releaseUpdate(activePlayer);

                                float sX = key.rect.getX() - 0.1875f;
                                float sY = key.rect.getY() - 0.1875f;
                                sparkle.setPosition(sX, sY);

                                turnNum += 1;

                                if (Objects.equals(activePlayer, "red")) {
                                    if (status) {
                                        redTiles.add(key.getName());
                                        if (Objects.equals(key.getName(), "M") || Objects.equals(key.getName(), "Z")) {
                                            sparkle.setSize(1.59375f, 1.09375f);
                                            sparkle.setRegion(redSpkL);
                                        } else {
                                            sparkle.setSize(1.125f, 1.09375f);
                                            sparkle.setRegion(redSpk);
                                        }
                                        activePlayer = "blue";
                                    } else {
                                        invKey.setPosition(1.125f, 2.0f);
                                        cooldown = 120;
                                    }
                                } else if (Objects.equals(activePlayer, "blue")) {
                                    if (status) {
                                        blueTiles.add(key.getName());
                                        if (Objects.equals(key.getName(), "M") || Objects.equals(key.getName(), "Z")) {
                                            sparkle.setSize(1.59375f, 1.09375f);
                                            sparkle.setRegion(blueSpkL);
                                        } else {
                                            sparkle.setSize(1.125f, 1.09375f);
                                            sparkle.setRegion(blueSpk);
                                        }
                                        activePlayer = "red";
                                    } else {
                                        invKey.setPosition(13.0f, 2.0f);
                                        cooldown = 120;
                                    }
                                }
                            }
                        }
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
        redScore.update();
        blueScore.update();

        if (cooldown > 0) {
            cooldown -= 1;
        } else {
            invKey.setPosition(100, 100);
        }

        if (Objects.equals(activePlayer, "red")) {
            redActive.setRegion(redA);
            blueActive.setRegion(blueI);
        } else if (Objects.equals(activePlayer, "blue")) {
            redActive.setRegion(redI);
            blueActive.setRegion(blueA);
        } else {
            redActive.setRegion(redI);
            blueActive.setRegion(blueI);
        }

        for (String win : wincons) {
            char[] winA = win.toCharArray();

            if (redTiles.contains(String.valueOf(winA[0])) && redTiles.contains(String.valueOf(winA[1])) && redTiles.contains(String.valueOf(winA[2]))) {
                redScore.updateScore(1);
                reset();

            } else if (blueTiles.contains(String.valueOf(winA[0])) && blueTiles.contains(String.valueOf(winA[1])) && blueTiles.contains(String.valueOf(winA[2]))) {
                blueScore.updateScore(1);
                reset();
            }
        }
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);

        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        game.batch.begin();

        game.batch.draw(backdrop, 0.0f, 0.0f, 16.0f, 9.0f);
        game.batch.draw(version, 0.0f, 0.0f, 16.0f, 0.40625f);

        info.draw(game.batch);
        discord.draw(game.batch);
        SFX.draw(game.batch);
        music.draw(game.batch);
        escape.draw(game.batch);

        for (KeyBase key : keys) {
            key.draw(game.batch);
        }

        redActive.draw(game.batch);
        blueActive.draw(game.batch);

        sparkle.draw(game.batch);

        redScore.draw();
        blueScore.draw();
        invKey.draw(game.batch);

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

    private void reset() {
        redTiles.clear();
        blueTiles.clear();
        turnNum = 0;
        sparkle.setPosition(100, 100);
        for (KeyBase key : keys) {
            key.setOwner(null);
        }
        Random rand = new Random();
        boolean first = rand.nextBoolean();
        if (first) {
            activePlayer = "red";
        } else {
            activePlayer = "blue";
        }
    }

    @Override
    public void dispose() {
        atlasD.dispose();
        atlasR.dispose();
        backdrop.dispose();
        redSpk.dispose();
        redSpkL.dispose();
        blueSpk.dispose();
        blueSpkL.dispose();
        redA.dispose();
        redI.dispose();
        blueA.dispose();
        blueI.dispose();
        for (KeyBase key : keys) {
            key.dispose();
        }
        invKeyT.dispose();
    }
}
