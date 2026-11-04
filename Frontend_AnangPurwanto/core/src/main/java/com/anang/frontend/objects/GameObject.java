package com.anang.frontend.objects;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public abstract class GameObject implements Collidable {
    protected static float x;
    protected static float y;
    protected static float width;
    protected static float height;
    protected float speed;
    protected Color color;

    // Soal 5: Attribute active
    protected boolean active = true;

    protected TextureRegion sprite;
    protected Animation<TextureRegion> animation;
    protected float stateTime = 0f;

    public GameObject(float x, float y, float width, float height, float speed, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
        this.color = color;
    }

    // Soal 6: Method isDestroyed dan destroy
    public boolean isDestroyed() {
        return !active;
    }

    public void destroy() {
        this.active = false;
    }

    // Soal 7: Update Method render() dengan ShapeRenderer (Fallback)
    public void render(ShapeRenderer shapeRenderer) {
        if (shapeRenderer != null && color != null && active) {
            shapeRenderer.setColor(color);
            shapeRenderer.rect(x, y, width, height);
        }
    }

    public void render(SpriteBatch batch) {
        if (batch != null && active) {
            if (animation != null) {
                TextureRegion currentFrame = animation.getKeyFrame(stateTime, true);
                batch.draw(currentFrame, x, y, width, height);
            } else if (sprite != null) {
                batch.draw(sprite, x, y, width, height);
            }
        }
    }

    // Soal 8: Method isOffScreen() dengan toleransi 50px
    public boolean isOffScreen(float screenWidth, float screenHeight) {
        float margin = 50f;
        return (x < -margin || x > screenWidth + margin || y < -margin || y > screenHeight + margin);
    }

    // Getters & Setters
    public static float getX() { return x; }
    public void setX(float x) { this.x = x; }

    public static float getY() { return y; }
    public void setY(float y) { this.y = y; }

    public float getWidth() { return width; }
    public void setWidth(float width) { if (width > 0) this.width = width; }

    public float getHeight() { return height; }
    public void setHeight(float height) { if (height > 0) this.height = height; }

    public float getSpeed() { return speed; }
    public void setSpeed(float speed) { if (speed >= 0) this.speed = speed; }

    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }

    public TextureRegion getSprite() { return sprite; }
    public void setSprite(TextureRegion sprite) { this.sprite = sprite; }

    public Animation<TextureRegion> getAnimation() { return animation; }
    public void setAnimation(Animation<TextureRegion> animation) { this.animation = animation; }

    @Override
    public static Rectangle getCoreHitbox() {
        return new Rectangle(this.x, this.y, this.width, this.height);
    }

    @Override
    public Rectangle getGrazeHitbox() {
        return new Rectangle(this.x - 10, this.y - 10, this.width + 20, this.height + 20);
    }

    @Override
    public void onCollision(Collidable other) {}

    public void update(float delta) {
        if (active) {
            this.stateTime += delta;
        }
    }
}
