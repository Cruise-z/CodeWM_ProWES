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
    // Verify that we can create a Game instance
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that game entities are properly initialized
    Tank player = game.getPlayer();
    assertNotNull("Player tank should be initialized", player);
    
    Tank[] enemies = game.getEnemies();
    assertNotNull("Enemy tanks array should be initialized", enemies);
    assertEquals("There should be 3 enemy tanks", 3, enemies.length);
    
    for (int i = 0; i < enemies.length; i++) {
      assertNotNull("Enemy tank " + i + " should be initialized", enemies[i]);
    }
    
    // Verify that game systems are initialized
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
    assertNotNull("Map should be initialized", game.getMap());
    
    // Verify that bullets array is initialized
    Bullet[] bullets = game.getBullets();
    assertNotNull("Bullets array should be initialized", bullets);
  }

  /**
   * Tests core rule: bullet movement and collision detection.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBulletMovementAndCollision() {
    // Create a simple game scenario
    Game game = new Game();
    
    // Create a bullet at a known position
    Bullet bullet = new Bullet(100, 100);
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Verify bullet was added
    Bullet[] bullets = game.getBullets();
    assertEquals("Should have 1 bullet after adding", 1, bullets.length);
    assertEquals("Bullet should be at correct X position", 100, bullets[0].getX());
    assertEquals("Bullet should be at correct Y position", 100, bullets[0].getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals("Bullet should have moved up by 10", 90, bullet.getY());
    
    // Test collision detection with map boundaries
    Map map = game.getMap();
    assertTrue("Bullet should be within map boundaries initially", 
        game.isWithinBounds(bullet));
    
    // Move bullet outside of bounds
    bullet = new Bullet(1000, 1000); // Outside of 800x600 map
    game.addBullet(bullet);
    
    // Verify bullet gets removed when out of bounds
    game.updateBullets(); // This should remove the bullet
    bullets = game.getBullets();
    assertEquals("Bullet outside bounds should be removed", 0, bullets.length);
  }
}