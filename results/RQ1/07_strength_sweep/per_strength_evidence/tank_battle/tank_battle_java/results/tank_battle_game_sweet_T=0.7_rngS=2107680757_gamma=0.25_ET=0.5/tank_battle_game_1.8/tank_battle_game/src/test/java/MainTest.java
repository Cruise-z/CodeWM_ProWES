/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull("Game instance should not be null", game);

    // Test that game entities are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests a small core rule: collision detection between player and enemy tanks.
   * This ensures the core collision logic works correctly.
   */
  @Test
  public void testPlayerEnemyCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank and first enemy
    Tank player = game.getPlayer();
    Tank[] enemies = game.getEnemies();
    Tank enemy = enemies[0];
    
    // Verify initial health
    int initialPlayerHealth = player.getHealth();
    int initialEnemyHealth = enemy.getHealth();
    
    // Simulate a collision by setting positions close together
    player.setX(enemy.getX() - 10); // Position player near enemy
    player.setY(enemy.getY() - 10);
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(player, enemies, game.getBullets(), game.getMap());
    
    // Check that both tanks lost health due to collision
    assertTrue("Player health should decrease after collision",
        player.getHealth() < initialPlayerHealth);
    assertTrue("Enemy health should decrease after collision",
        enemy.getHealth() < initialEnemyHealth);
  }

  /**
   * Tests bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at a specific position
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Check that bullet moved upwards (negative Y direction)
    assertEquals("Bullet X position should remain unchanged", initialX, bullet.getX());
    assertTrue("Bullet Y position should decrease after moving", bullet.getY() < initialY);
  }

  /**
   * Tests tank movement functionality.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at a specific position
    Tank tank = new Tank(100, 100, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Check that tank moved horizontally (positive X direction)
    assertTrue("Tank X position should increase after moving", tank.getX() > initialX);
    assertEquals("Tank Y position should remain unchanged", initialY, tank.getY());
  }
}