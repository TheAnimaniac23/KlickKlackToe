package com.KlickKlackToe.Menus.Gamemodes;

import com.KlickKlackToe.Main;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

import java.util.Collections;

public class Scorekeeper {

    final Main game;

    private final String owner;
    private final float boundX;
    private final float boundY;
    private int score = 0;

    private TextureAtlas atlas;
    private Sprite d1;
    private Sprite d2;
    private Sprite d3;
    private Sprite d4;
    private Sprite d5;
    private Sprite d6;

    public Scorekeeper(final Main game, String owner, float boundX, float boundY) {
        this.game = game;
        this.owner = owner;
        this.boundX = boundX;
        this.boundY = boundY;

        atlas = game.manager.get("Misc/ScoreNumber.atlas", TextureAtlas.class);

        d1 = new Sprite(atlas.findRegion("0"));
        d2 = new Sprite(atlas.findRegion("0"));
        d3 = new Sprite(atlas.findRegion("0"));
        d4 = new Sprite(atlas.findRegion("0"));
        d5 = new Sprite(atlas.findRegion("0"));
        d6 = new Sprite(atlas.findRegion("0"));

        d1.setSize(0.3125f, 0.53125f);
        d2.setSize(0.3125f, 0.53125f);
        d3.setSize(0.3125f, 0.53125f);
        d4.setSize(0.3125f, 0.53125f);
        d5.setSize(0.3125f, 0.53125f);
        d6.setSize(0.3125f, 0.53125f);

        d6.setPosition(boundX+0.0625f, boundY-0.59375f);
        d5.setPosition(boundX+0.375f, boundY-0.59375f);
        d4.setPosition(boundX+0.6875f, boundY-0.59375f);
        d3.setPosition(boundX+1.0f, boundY-0.59375f);
        d2.setPosition(boundX+1.3125f, boundY-0.59375f);
        d1.setPosition(boundX+1.625f, boundY-0.59375f);
    }

    public int getScore() {
        return score;
    }

    public int updateScore(int points) {
        this.score += points;
        return this.score;
    }

    public int setScore(int score) {
        this.score = score;
        return this.score;
    }

    public String getOwner() {
        return owner;
    }

    public boolean update() {
        String temp1 = String.valueOf(score);
        String temp2 = new StringBuilder(temp1).reverse().toString();
        char[] temp3 = temp2.toCharArray();

        d1.setRegion(atlas.findRegion(String.valueOf(temp3[0])));
        if (score > 9) {
            d2.setRegion(atlas.findRegion(String.valueOf(temp3[1])));
        }
        if (score > 99) {
            d3.setRegion(atlas.findRegion(String.valueOf(temp3[2])));
        }
        if (score > 999) {
            d4.setRegion(atlas.findRegion(String.valueOf(temp3[3])));
        }
        if (score > 9999) {
            d5.setRegion(atlas.findRegion(String.valueOf(temp3[4])));
        }
        if (score > 99999) {
            d6.setRegion(atlas.findRegion(String.valueOf(temp3[5])));
        }

        return true;
    }

    public void draw() {
        d1.draw(game.batch);
        d2.draw(game.batch);
        d3.draw(game.batch);
        d4.draw(game.batch);
        d5.draw(game.batch);
        d6.draw(game.batch);
    }
}
