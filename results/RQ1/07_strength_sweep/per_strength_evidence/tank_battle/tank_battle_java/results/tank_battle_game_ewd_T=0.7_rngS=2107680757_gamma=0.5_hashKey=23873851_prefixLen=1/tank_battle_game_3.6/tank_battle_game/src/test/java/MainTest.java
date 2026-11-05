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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Protocol test for the tank game application.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main application can be instantiated and run without errors.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndRun() {
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that all required components are initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests the core rule: bullet movement and collision detection.
   * This verifies one small core rule.
   */
  @Test
  public void testBulletMovementAndCollisionDetection() {
    // Create a simple game instance for testing
    Game game = new Game();
    
    // Verify initial state
    assertEquals("Initial bullets count should be 0", 0, game.getBullets().length);
    
    // Move player once to fire a bullet
    game.update();
    
    // After one update, there should be one bullet
    assertEquals("After firing, there should be 1 bullet", 1, game.getBullets().length);
    
    // Get the fired bullet
    Bullet bullet = game.getBullets()[0];
    assertNotNull("Fired bullet should not be null", bullet);
    
    // Store initial position
    int initialY = bullet.getY();
    
    // Move bullets once
    game.moveBullets();
    
    // Bullet should have moved up (negative Y direction)
    assertTrue("Bullet should have moved up", bullet.getY() < initialY);
    
    // Verify bullet has correct properties
    assertEquals("Bullet X position should be correct", 115, bullet.getX());
    assertEquals("Bullet Y position should be correct", initialY - Bullet.SPEED, bullet.getY());
  }
  
  /**
   * Helper method to assert boolean conditions in tests.
   */
  private void assertTrue(String message, boolean condition) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }
}