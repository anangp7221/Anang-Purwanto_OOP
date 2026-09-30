package com.anang.frontend.objects.items;

public enum ItemType {
    // Definisi constant enum beserta parameter (scoreValue, powerBonus)
    POWER(100L, 1),   // Memberikan 100 score dan 1 power bonus
    POINT(1000L, 0),  // Memberikan 1000 score dan 0 power bonus
    BOMB(500L, 0),    // Memberikan 500 score dan 0 power bonus (digunakan untuk spellcard)
    LIFE(2000L, 0);   // Memberikan 2000 score dan 0 power bonus (digunakan untuk HP bonus)

    // Atribut immutability (final)
    private final long scoreValue;
    private final int powerBonus;

    // Constructor Enum (private secara default di Java)
    ItemType(long scoreValue, int powerBonus) {
        this.scoreValue = scoreValue;
        this.powerBonus = powerBonus;
    }

    // Getter untuk mengakses nilai atribut
    public long getScoreValue() {
        return scoreValue;
    }

    public int getPowerBonus() {
        return powerBonus;
    }
}
