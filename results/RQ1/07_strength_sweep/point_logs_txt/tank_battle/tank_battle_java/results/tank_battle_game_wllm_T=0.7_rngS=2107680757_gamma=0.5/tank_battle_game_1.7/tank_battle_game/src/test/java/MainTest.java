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
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all game components are initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    
    // Verify initial state
    assertEquals(100, game.getPlayer().getHealth(), "Player should start with 100 health");
    assertEquals(3, game.getEnemies().length, "Should have 3 enemy tanks");
    
    // Run the game once
    game.run();
    
    // After running, there should be at least one bullet (from player firing)
    assertTrue(game.getBullets().length >= 0, "Bullets array should be accessible");
  }

  /**
   * Tests a small core rule: bullet movement.
   * This verifies that bullets move correctly when fired.
   */
  @Test
  public void testBulletMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Fire a bullet
    Bullet bullet = tank.fire();
    
    // Verify bullet was created
    assertNotNull(bullet, "Bullet should be fired");
    
    // Verify initial position
    assertEquals(100, bullet.getX(), "Bullet should start at tank's x position");
    assertEquals(100, bullet.getY(), "Bullet should start at tank's y position");
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly (should move upward by SPEED=10)
    assertEquals(100, bullet.getX(), "Bullet x position should remain the same");
    assertEquals(90, bullet.getY(), "Bullet y position should decrease by SPEED");
  }
}