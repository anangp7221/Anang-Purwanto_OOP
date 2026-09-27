package com.anang.frontend;

import com.anang.frontend.objects.Player;
import com.anang.frontend.objects.enemies.Enemy;
import com.anang.frontend.objects.enemies.Fairy;
import com.anang.frontend.objects.enemies.Boss;
import com.anang.frontend.objects.items.Item;
import com.anang.frontend.objects.bullets.Bullet; // Import untuk Modul 4
import com.anang.frontend.objects.items.ItemType;

public class Test {
    public static void main(String[] args) {
        System.out.println("=== TOUHOU OOP PRACTICUM - MODULE 1: BASIC CLASSES & OBJECT INTERACTION ===");

        // Instantiating objects (Player and Enemy)
        Player reimu = new Player("Reimu Hakurei", 100, 15, 3);
        Enemy fairyBoss = new Fairy("Cirno (Stage 2 Boss)", 50);

        System.out.println("\n--- Initial Battle State ---");
        System.out.println("Player: " + reimu.getName() + " | HP: " + reimu.getHp() + " | Power: " + reimu.getPower() + " | SpellCards: " + reimu.getSpellCards());
        System.out.println("Enemy:  " + fairyBoss.getName() + " | HP: " + fairyBoss.getHp());

        System.out.println("\n--- Turn 1: Player Shoots Enemy ---");
        reimu.shoot(fairyBoss);

        System.out.println("\n--- Turn 2: Enemy Counter-attacks ---");
        fairyBoss.takeDamage(30);

        System.out.println("\n--- Turn 3: Player Shoots Enemy Finishing Blow ---");
        reimu.shoot(fairyBoss);

        System.out.println("\n--- Turn 4: Enemy Deals Fatal Damage to Reimu ---");
        reimu.takeDamage(80);

        System.out.println("\n=== Battle Simulation Complete ===");

        // ==========================================
        // MODULE 2: ENCAPSULATION, INHERITANCE & SCORE SYSTEM
        // ==========================================
        System.out.println("\n\n=== TOUHOU OOP PRACTICUM - MODULE 2: ENCAPSULATION, INHERITANCE & SCORE SYSTEM ===");

        // Instantiating polymorphic objects
        Player reimu2 = new Player("Reimu Hakurei", 100, 15, 3);
        Fairy fairy = new Fairy("Stage 1 Fairy", 20);
        Boss cirno = new Boss("Cirno (Stage 2 Boss)", 150);
        Item pointItem = new Item(200, 450, 12, 12, 120f, ItemType.POINT, 1000L);

        System.out.println("\n--- Testing Encapsulation & Inheritance ---");
        System.out.println("Player: " + reimu2.getName() + " | Position: (" + reimu2.getX() + ", " + reimu2.getY() + ")");
        System.out.println("Fairy:  " + fairy.getName() + " | Defeat Worth: " + fairy.getScoreValue() + " pts");
        System.out.println("Boss:   " + cirno.getName() + " | Defeat Worth: " + cirno.getScoreValue() + " pts | Size: " + cirno.getWidth() + "x" + cirno.getHeight());
        System.out.println("Item:   " + pointItem.getItemType() + " | Value: " + pointItem.getScoreValue() + " pts | Speed: " + pointItem.getSpeed());

        System.out.println("\n--- Testing Item Movement Update ---");
        System.out.println("Initial Item Y: " + pointItem.getY());
        pointItem.update(0.5f);
        System.out.println("Item Y after 0.5s update: " + pointItem.getY() + " (linear downward movement)");

        System.out.println("\n--- Testing Scoring System ---");
        System.out.println("Initial Score: " + reimu2.getScore());
        reimu2.shoot(fairy);
        reimu2.collectItem(pointItem);
        reimu2.shoot(cirno);
        System.out.println("Final Score: " + reimu2.getScore() + " pts");

        System.out.println("\n=== Module 2 Test Completed Successfully ===");

        // ==========================================
        // MODULE 4: BULLETS & DESTRUCTION MECHANICS
        // ==========================================
        System.out.println("\n\n=== TOUHOU OOP PRACTICUM - MODULE 4: BULLETS & DESTRUCTION MECHANICS ===");

        Player reimu4 = new Player("Reimu Hakurei", 100, 15, 3);
        Bullet bullet = reimu4.shootBullet();

        System.out.println("Bullet Position: (" + bullet.getX() + ", " + bullet.getY() + ") | Damage: " + bullet.getDamage());
        bullet.update(0.1f);
        System.out.println("Bullet Y after 0.1s update: " + bullet.getY());
        System.out.println("Is bullet off screen? " + bullet.isOffScreen(640, 480));

        Fairy targetFairy = new Fairy("Stage 1 Fairy", 25);
        System.out.println("\n--- Testing Enemy Auto-Destroy on Defeat ---");
        targetFairy.takeDamage(bullet.getDamage());
        targetFairy.takeDamage(15); // Total damage = 40 (HP habis)
        System.out.println("Is fairy destroyed? " + targetFairy.isDestroyed());

        System.out.println("\n=== Module 4 Test Completed Successfully ===");
    }
}
