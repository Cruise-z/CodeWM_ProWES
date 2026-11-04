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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue(game instanceof Game);
    
    // Verify that player tank is initialized
    assertNotNull(game.getPlayer());
    
    // Verify that enemies array is initialized
    assertNotNull(game.getEnemies());
    
    // Verify that bullets array is initialized
    assertNotNull(game.getBullets());
    
    // Verify that map is initialized
    assertNotNull(game.getMap());
    
    // Verify that collision detector is initialized
    assertNotNull(game.getCollisionDetector());
    
    // Verify that score board is initialized
    assertNotNull(game.getScoreBoard());
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * This verifies that the collision detection logic works correctly.
   */
  @Test
  public void testBulletTankCollisionDetection() {
    // Create a test tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Create a test bullet at position (100, 100) - same position should collide
    Bullet bullet = new Bullet(100, 100);
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test collision detection
    boolean isColliding = collisionDetector.isColliding(bullet, tank);
    
    // Should be colliding since they're at the same position
    assertTrue(isColliding);
    
    // Create a bullet at position (150, 150) - should not collide
    Bullet bullet2 = new Bullet(150, 150);
    
    // Test collision detection
    isColliding = collisionDetector.isColliding(bullet2, tank);
    
    // Should not be colliding since they're far apart
    assertFalse(isColliding);
  }

  /**
   * Tests basic tank movement functionality.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (50, 50)
    Tank tank = new Tank(50, 50);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Check that tank moved
    assertEquals(initialX + 10, tank.getX());
    assertEquals(initialY + 10, tank.getY());
  }

  /**
   * Tests bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Check that bullet moved upward (decreased Y)
    assertEquals(initialY - 15, bullet.getY());
  }

  /**
   * Tests that the game correctly identifies when it's over.
   */
  @Test
  public void testGameOverCondition() {
    // Create a new game
    Game game = new Game();
    
    // Initially, game should not be over
    assertFalse(game.isGameOver());
    
    // Destroy player tank
    game.getPlayer().takeDamage(100);
    
    // Game should now be over because player is destroyed
    assertTrue(game.isGameOver());
  }

  /**
   * Helper method to verify that an object is not null.
   * This is needed because assertNotNull is not available in older JUnit versions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Expected object to not be null");
    }
  }
}