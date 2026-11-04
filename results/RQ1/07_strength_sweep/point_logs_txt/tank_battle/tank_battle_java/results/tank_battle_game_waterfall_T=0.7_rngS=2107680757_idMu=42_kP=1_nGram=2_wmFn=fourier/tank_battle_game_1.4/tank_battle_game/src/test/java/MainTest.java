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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertEquals(100, game.getPlayer().getX());
    assertEquals(100, game.getPlayer().getY());
    assertEquals(10, game.getPlayer().getHealth());
    
    // Verify that enemies are initialized
    Tank[] enemies = game.getEnemies();
    assertTrue(enemies.length > 0);
    assertEquals(10, enemies.length);
    
    // Verify that the first enemy is properly initialized
    assertEquals(200, enemies[0].getX());
    assertEquals(200, enemies[0].getY());
    assertEquals(10, enemies[0].getHealth());
    
    // Verify map is initialized
    assertNotNull(game.getMap());
    
    // Verify collision detector is initialized
    assertNotNull(game.getCollisionDetector());
    
    // Verify score board is initialized
    assertNotNull(game.getScoreBoard());
  }

  /**
   * Tests a small core rule: collision detection between tank and bullet.
   * This verifies the collision detection logic works correctly.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a simple game setup for testing
    Game game = new Game();
    
    // Create a bullet at the same position as the player tank
    Bullet bullet = new Bullet(100, 100);
    
    // Manually place the bullet in the game's bullet array
    game.getBullets()[0] = bullet;
    
    // Get the collision detector and run collision detection
    CollisionDetector detector = game.getCollisionDetector();
    detector.detectCollisions(game);
    
    // After collision detection, the bullet should be removed
    assertNull(game.getBullets()[0]);
    
    // Player should have taken damage
    assertEquals(9, game.getPlayer().getHealth());
  }
  
  /**
   * Helper method to check if object is not null.
   * This is a simplified version of assertNotNul for demonstration purposes.
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null, "Object should not be null");
  }
  
  /**
   * Helper method to check if object is null.
   * This is a simplified version of assertNull for demonstration purposes.
   */
  private void assertNull(Object obj) {
    assertTrue(obj == null, "Object should be null");
  }
}