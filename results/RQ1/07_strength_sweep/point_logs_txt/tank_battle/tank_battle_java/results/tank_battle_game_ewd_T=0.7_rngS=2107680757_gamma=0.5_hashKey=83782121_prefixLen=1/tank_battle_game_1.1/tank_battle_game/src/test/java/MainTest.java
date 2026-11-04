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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all required components are properly initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    
    // Verify that enemies array is properly initialized
    Tank[] enemies = game.getEnemies();
    assertNotNull(enemies, "Enemies array should not be null");
    assertEquals(10, enemies.length, "Enemies array should have 10 elements");
    
    // Verify that bullets array is properly initialized
    Bullet[] bullets = game.getBullets();
    assertNotNull(bullets, "Bullets array should not be null");
    assertEquals(100, bullets.length, "Bullets array should have 100 elements");
  }

  /**
   * Tests a small core rule: collision detection between tank and bullet.
   * This verifies the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create a game instance
    Game game = new Game();
    
    // Create a tank and a bullet at the same position to simulate collision
    Tank tank = new Tank(100, 100);
    Bullet bullet = new Bullet(100, 100);
    
    // Add the bullet to the game
    game.addBullet(bullet);
    
    // Manually set up the collision detector to test the collision logic
    CollisionDetector detector = game.getCollisionDetector();
    
    // Run collision detection
    detector.detectCollisions(game);
    
    // Verify that the bullet was removed from the game (collision occurred)
    Bullet[] bullets = game.getBullets();
    boolean bulletRemoved = true;
    for (Bullet b : bullets) {
      if (b == bullet) {
        bulletRemoved = false;
        break;
      }
    }
    assertTrue(bulletRemoved, "Bullet should be removed after collision");
    
    // Verify that the tank's health was reduced
    assertEquals(90, tank.getHealth(), "Tank health should be reduced by 10 after collision");
  }
}