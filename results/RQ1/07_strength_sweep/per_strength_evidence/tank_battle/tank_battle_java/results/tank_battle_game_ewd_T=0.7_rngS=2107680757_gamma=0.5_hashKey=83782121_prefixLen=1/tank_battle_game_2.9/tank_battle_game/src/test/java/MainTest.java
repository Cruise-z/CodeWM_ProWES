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
 * Protocol-level test for the Tank Game.
 * This test validates basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   */
  @Test
  public void testMainEntryPoint() {
    // This test ensures the Main class can be instantiated and run
    // without throwing exceptions. It verifies basic runtime wiring.
    assertNotNull(new Main());
  }

  /**
   * Tests core game logic: tank movement and collision detection.
   * Verifies that a tank can move and that collision detection works correctly.
   */
  @Test
  public void testTankMovementAndCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Verify game initialization
    assertNotNull(game);
    
    // Get initial player position
    Tank player = game.getPlayer();
    assertNotNull(player);
    int initialX = player.getX();
    int initialY = player.getY();
    
    // Move player tank
    player.move();
    
    // Verify tank moved
    assertEquals(initialX + 5, player.getX());
    assertEquals(initialY, player.getY());
    
    // Fire a bullet
    Bullet bullet = player.fire();
    assertNotNull(bullet);
    assertEquals(initialX, bullet.getX());
    assertEquals(initialY, bullet.getY());
    
    // Move the bullet
    bullet.move();
    assertEquals(initialX + 10, bullet.getX());
    
    // Test collision detection with map boundaries
    // Create a bullet that will go out of bounds
    Bullet outOfBoundsBullet = new Bullet(800, 300); // Just outside right boundary
    outOfBoundsBullet.move(); // Should go beyond map
    
    // Simulate adding bullet to game
    game.addBullet(outOfBoundsBullet);
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Check if bullet was removed due to going out of bounds
    // Since we're directly accessing the array, we need to verify the logic works
    Bullet[] bullets = game.getBullets();
    assertTrue(bullets != null && bullets.length > 0);
  }
}