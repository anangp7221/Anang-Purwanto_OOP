package com.anang.frontend.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Align;
import com.anang.frontend.network.ScoreEntry;
import com.anang.frontend.observers.GameObserver;

import java.util.ArrayList;
import java.util.List;

public class GameHUD implements GameObserver {
    private long score;
    private int hp;
    private int spellCards;
    private int power;
    private int grazeCount;
    private int lives = 3;

    private BitmapFont font;
    private ShapeRenderer shapeRenderer;

    // Tambahan atribut untuk Leaderboard & Run-End UI (Touhou Aspect Ratio 640x480)
    private static final float PLAYFIELD_CENTER_X = 32f + 384f / 2f;
    private static final float SIDEBAR_X = 432f;
    private static final float SIDEBAR_TEXT_X = 442f;
    private boolean stageClear = false;
    private String stageClearTitle = "=== STAGE 3 CLEAR! ===";
    private String activeBossName = null;
    private String activeSpellName = null;
    private float activeBossHpRatio = -1f;
    private String scoreboardStatus = null;
    private final List<String> leaderboardLines = new ArrayList<>();
    private GlyphLayout glyphLayout;

    public GameHUD() {
        // Diinisialisasi secara lazy saat rendering agar aman dijalankan pada pengujian CLI tanpa layar
    }

    @Override
    public void onScoreChanged(long newScore) {
        this.score = newScore;
    }

    @Override
    public void onHpChanged(int currentHp) {
        this.hp = currentHp;
    }

    @Override
    public void onSpellCardsChanged(int currentSpellCards) {
        this.spellCards = currentSpellCards;
    }

    @Override
    public void onPowerChanged(int currentPower) {
        this.power = currentPower;
    }

    @Override
    public void onGrazeChanged(int currentGraze) {
        this.grazeCount = currentGraze;
    }

    @Override
    public void onLivesChanged(int currentLives) {
        this.lives = currentLives;
    }

    public void renderBackground() {
        if (Gdx.graphics != null && Gdx.gl != null) {
            if (shapeRenderer == null) {
                shapeRenderer = new ShapeRenderer();
            }
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            shapeRenderer.setColor(Color.LIGHT_GRAY);
            // Playfield boundary box: X: 32..416, Y: 16..464 (Width 384, Height 448)
            shapeRenderer.rect(32, 16, 384, 448);

            // Sidebar boundary box: X: 432..SidebarRight, Y: 16..464 (Height 448)
            float sidebarWidth = getSidebarWidth();
            shapeRenderer.setColor(Color.DARK_GRAY);
            shapeRenderer.rect(SIDEBAR_X, 16, sidebarWidth, 448);
            shapeRenderer.end();

            if (activeBossName != null && activeBossHpRatio >= 0f && !stageClear && lives > 0) {
                float clampedRatio = Math.max(0f, Math.min(1f, activeBossHpRatio));
                float barX = 44f;
                float barY = 444f;
                float barWidth = 360f;
                float barHeight = 8f;

                shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                shapeRenderer.setColor(0.25f, 0.08f, 0.08f, 0.9f);
                shapeRenderer.rect(barX, barY, barWidth, barHeight);
                shapeRenderer.setColor(0.95f, 0.25f, 0.25f, 1f);
                shapeRenderer.rect(barX, barY, barWidth * clampedRatio, barHeight);
                shapeRenderer.end();
            }
        }
    }

    private float getSidebarWidth() {
        if (Gdx.graphics != null) {
            float availableRight = Gdx.graphics.getWidth() - 16f - SIDEBAR_X;
            if (availableRight > 0f) {
                return availableRight;
            }
        }
        return 192f;
    }

    public void render(SpriteBatch batch) {
        if (batch != null) {
            if (font == null && Gdx.files != null) {
                font = new BitmapFont();
                font.setColor(Color.WHITE);
            }

            if (font != null) {
                if (glyphLayout == null) {
                    glyphLayout = new GlyphLayout();
                }

                if (activeBossName != null && activeBossHpRatio >= 0f && !stageClear && lives > 0) {
                    String bossHeader = (activeSpellName != null && !activeSpellName.isEmpty())
                        ? activeBossName + " - " + activeSpellName
                        : activeBossName;
                    glyphLayout.setText(font, bossHeader, Color.GOLD, 360f, Align.left, false);
                    font.draw(batch, glyphLayout, 44f, 436f);
                }

                float sidebarWidth = getSidebarWidth();
                float maxTextWidth = Math.max(120f, sidebarWidth - 20f);
                float sidebarCenterX = SIDEBAR_X + sidebarWidth / 2f;

                drawSidebarText(batch, "== TOUHOU PRACTICUM ==", sidebarCenterX, 445, maxTextWidth, true);
                drawSidebarText(batch, "HiScore: " + String.format("%09d", Math.max(score, 999990L)), SIDEBAR_TEXT_X, 415, maxTextWidth, false);
                drawSidebarText(batch, "Score:   " + String.format("%09d", score), SIDEBAR_TEXT_X, 385, maxTextWidth, false);
                drawSidebarText(batch, "Player:  " + (lives > 0 ? "* ".repeat(lives).trim() : "GAME OVER"), SIDEBAR_TEXT_X, 355, maxTextWidth, false);
                drawSidebarText(batch, "Bombs:   " + (spellCards > 0 ? "* ".repeat(spellCards).trim() : "0"), SIDEBAR_TEXT_X, 325, maxTextWidth, false);
                drawSidebarText(batch, "Power:   " + power + " / 128", SIDEBAR_TEXT_X, 295, maxTextWidth, false);
                drawSidebarText(batch, "Graze:   " + grazeCount, SIDEBAR_TEXT_X, 265, maxTextWidth, false);

                drawSidebarText(batch, "--- CONTROLS ---", sidebarCenterX, 215, maxTextWidth, true);
                drawSidebarText(batch, "WASD/Arr : Move", SIDEBAR_TEXT_X, 185, maxTextWidth, false);
                drawSidebarText(batch, "Shift    : Focus", SIDEBAR_TEXT_X, 155, maxTextWidth, false);
                drawSidebarText(batch, "Z / J    : Shoot", SIDEBAR_TEXT_X, 125, maxTextWidth, false);
                drawSidebarText(batch, "X / K    : Bomb", SIDEBAR_TEXT_X, 95, maxTextWidth, false);
                drawSidebarText(batch, "R        : Restart", SIDEBAR_TEXT_X, 65, maxTextWidth, false);

                if (stageClear || lives <= 0) {
                    renderRunEndLeaderboard(batch);
                }
            }
        }
    }

    private void drawSidebarText(SpriteBatch batch, String text, float x, float y, float maxWidth, boolean centered) {
        if (text == null) return;
        glyphLayout.setText(font, text, Color.WHITE, maxWidth, centered ? Align.center : Align.left, false);
        font.draw(batch, glyphLayout, centered ? x - maxWidth / 2f : x, y);
    }

    private void renderRunEndLeaderboard(SpriteBatch batch) {
        Color titleColor = stageClear ? Color.GOLD : Color.SALMON;
        drawCenteredOnPlayfield(batch, stageClear ? stageClearTitle : "=== GAME OVER ===", 370f, titleColor);

        drawCenteredOnPlayfield(batch, "--- LEADERBOARD ---", 330f, Color.WHITE);
        if (scoreboardStatus != null) {
            drawCenteredOnPlayfield(batch, scoreboardStatus, 302f, Color.LIGHT_GRAY);
        }

        float startY = (scoreboardStatus != null) ? 272f : 292f;
        for (int i = 0; i < leaderboardLines.size(); i++) {
            drawCenteredOnPlayfield(batch, leaderboardLines.get(i), startY - i * 24f, Color.WHITE);
        }

        drawCenteredOnPlayfield(batch, "Score: " + String.format("%09d", score), 145f, Color.YELLOW);
        drawCenteredOnPlayfield(batch, "Press R to Restart", 110f, Color.WHITE);
    }

    private void drawCenteredOnPlayfield(SpriteBatch batch, String text, float y, Color color) {
        if (text == null) return;
        glyphLayout.setText(font, text, color, 340f, Align.center, false);
        font.draw(batch, glyphLayout, PLAYFIELD_CENTER_X - 170f, y);
    }

    public void setStageClear(boolean stageClear) { this.stageClear = stageClear; }
    public void setStageClearTitle(String stageClearTitle) {
        if (stageClearTitle != null && !stageClearTitle.isEmpty()) {
            this.stageClearTitle = stageClearTitle;
        }
    }
    public void setBossStatus(String bossName, String spellName, int hp, int maxHp) {
        this.activeBossName = bossName;
        this.activeSpellName = spellName;
        this.activeBossHpRatio = (maxHp > 0) ? ((float) hp / (float) maxHp) : -1f;
    }
    public void clearBossStatus() {
        this.activeBossName = null;
        this.activeSpellName = null;
        this.activeBossHpRatio = -1f;
    }
    public void setScoreboardStatus(String status) { this.scoreboardStatus = status; }

    public void showLeaderboard(List<ScoreEntry> entries) {
        leaderboardLines.clear();
        for (int i = 0; i < entries.size(); i++) {
            ScoreEntry entry = entries.get(i);
            leaderboardLines.add((i + 1) + ". " + entry.getPlayerName() + "  " + String.format("%09d", entry.getPoint()));
        }
    }

    public void clearScoreboard() {
        stageClear = false;
        clearBossStatus();
        scoreboardStatus = null;
        leaderboardLines.clear();
    }

    public void dispose() {
        if (font != null) font.dispose();
        if (shapeRenderer != null) shapeRenderer.dispose();
    }

    public ShapeRenderer getShapeRenderer() {
        return shapeRenderer;
    }

    public long getScore() { return score; }
    public int getHp() { return hp; }
    public int getLives() { return lives; }
    public int getSpellCards() { return spellCards; }
    public int getPower() { return power; }
    public int getGrazeCount() { return grazeCount; }
}
