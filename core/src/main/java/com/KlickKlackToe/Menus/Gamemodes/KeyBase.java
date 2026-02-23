package com.KlickKlackToe.Menus.Gamemodes;

import com.KlickKlackToe.Main;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Rectangle;

import java.util.Objects;

public class KeyBase {

    final Main game;
    private final String name;
    private String[] neighbors;
    private String owner;
    private Boolean pressed = false;

    private TextureAtlas atlasR;
    private TextureAtlas atlasD;

    private Sprite sprite;
    public Rectangle rect;

    public KeyBase(final Main game, String name, String[] neighbors, float x, float y, float six, float siy, String owner) {
        this.game = game;
        this.name = name;
        this.neighbors = neighbors;
        this.owner = owner;

        atlasD = game.manager.get("Buttons/GameMenu_Depressed.atlas", TextureAtlas.class);
        atlasR = game.manager.get("Buttons/GameMenu_Raised.atlas", TextureAtlas.class);

        if (this.owner == "red") {
            sprite = new Sprite(atlasR.findRegion(this.name+"RR"));
        } else if (this.owner == "blue") {
            sprite = new Sprite(atlasR.findRegion(this.name+"BR"));
        } else {
            sprite = new Sprite(atlasR.findRegion(this.name + "NR"));
        }
        sprite.setSize(six, siy);
        sprite.setPosition(x, y);

        rect = new Rectangle();
        rect.set(sprite.getX(), sprite.getY(), sprite.getWidth(), sprite.getHeight());
    }

    public void pressUpdate() {
        pressed = true;
        if (Objects.equals(owner, "red")) {
            sprite.setRegion(atlasD.findRegion(name+"RD"));
        } else if (Objects.equals(owner, "blue")) {
            sprite.setRegion(atlasD.findRegion(name+"BD"));
        } else {
            sprite.setRegion(atlasD.findRegion(name+"ND"));
        }
    }

    public boolean releaseUpdate(String owner) {
        pressed = false;
        if (this.owner == null) {
            this.owner = owner;
            if (Objects.equals(this.owner, "red")) {
                sprite.setRegion(atlasR.findRegion(name+"RR"));
            } else if (Objects.equals(this.owner, "blue")) {
                sprite.setRegion(atlasR.findRegion(name+"BR"));
            }
            return true;
        } else {
            if (this.owner == "red") {
                sprite.setRegion(atlasR.findRegion(this.name + "RR"));
            } else if (this.owner == "blue") {
                sprite.setRegion(atlasR.findRegion(this.name + "BR"));
            } else {
                sprite.setRegion(atlasR.findRegion(this.name + "NR"));
            }
            return false;
        }
    }

    public String getOwner() {
        return owner;
    }

    public String setOwner(String owner) {
        this.owner = owner;
        sprite.setRegion(atlasR.findRegion(this.name+"NR"));
        return this.owner;
    }

    public String[] getNeighbors() {
        return neighbors;
    }

    public void setNeighbors(String[] neighbors) {
        this.neighbors = neighbors;
    }

    public String getName() {
        return name;
    }

    public Boolean getPressed() {
        return pressed;
    }

    public void draw(SpriteBatch batch) {
        sprite.draw(batch);
    }

    public void dispose() {
        atlasD.dispose();
        atlasR.dispose();
    }

}
