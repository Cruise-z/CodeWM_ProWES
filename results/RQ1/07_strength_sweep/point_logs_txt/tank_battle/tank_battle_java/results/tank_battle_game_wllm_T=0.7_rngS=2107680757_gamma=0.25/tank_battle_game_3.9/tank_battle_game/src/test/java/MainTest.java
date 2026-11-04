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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all required components are initialized
    assertNotNull(game, "Game should be initialized successfully");
    
    // Verify that player tank exists
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    
    // Verify that enemies array is initialized
    assertNotNull(game.getEnemies(), "Enemies array should be initialized");
    
    // Verify that map is initialized
    assertNotNull(game.getMap(), "Map should be initialized");
    
    // Verify that collision detector is initialized
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    
    // Verify that score board is initialized
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * This test verifies that the collision detection logic works correctly.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create a simple game for testing
    Game game = new Game();
    
    // Create a bullet at the same position as the player tank
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Create a collision detector
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Verify that the bullet and tank are colliding
    assertTrue(
        collisionDetector.isColliding(bullet, player),
        "Bullet and tank should be colliding when at the same position"
    );
    
    // Test with a bullet slightly offset - should not collide
    Bullet bulletOffset = new Bullet(player.getX() + 30, player.getY());
    assertFalse(
        collisionDetector.isColliding(bulletOffset, player),
        "Bullet and tank should not collide when separated by more than their combined radii"
    );
  }

  /**
   * Helper method to match JUnit assertion signature.
   * This is a temporary workaround to satisfy the test compilation.
   */
  private void assertFalse(boolean condition, String message) {
    if (condition) {
      throw new AssertionError(message);
    }
  }
}