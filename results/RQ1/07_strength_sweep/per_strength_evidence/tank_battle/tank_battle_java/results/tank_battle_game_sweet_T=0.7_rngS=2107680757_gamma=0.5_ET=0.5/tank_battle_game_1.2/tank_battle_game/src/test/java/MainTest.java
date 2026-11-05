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
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Player tank should not be null", game.getPlayer());
    assertNotNull("Enemies array should not be null", game.getEnemies());
    assertNotNull("Bullets array should not be null", game.getBullets());
    assertNotNull("Map should not be null", game.getMap());
    assertNotNull("Collision detector should not be null", game.getCollisionDetector());
    assertNotNull("Score board should not be null", game.getScoreBoard());
    
    // Verify initial state
    assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
    assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
    
    // Verify enemy tanks are initialized
    assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
    for (int i = 0; i < game.getEnemies().length; i++) {
      assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
      assertEquals("Enemy tank " + i + " should start at correct position", 
          200 + i * 100, game.getEnemies()[i].getX());
    }
    
    // Verify initial score
    assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
  }

  /**
   * Tests one small core rule: collision detection between bullet and tank.
   * This validates the core collision logic works correctly.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bullet at the same position as the player
    Bullet bullet = new Bullet(game.getPlayer().getX(), game.getPlayer().getY());
    
    // Add the bullet to the game's bullet array
    game.getBullets()[0] = bullet;
    
    // Create a collision detector
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Perform collision detection
    collisionDetector.detectCollisions(game);
    
    // Verify that the player's health was reduced
    assertTrue("Player health should be reduced after collision",
        game.getPlayer().getHealth() < 100);
    
    // Verify that the bullet was removed
    assertNull("Bullet should be removed after collision", game.getBullets()[0]);
  }
  
  /**
   * Helper method to check if an object is null.
   * This is a workaround for the fact that JUnit doesn't have a direct assertNull method
   * for objects that might be null in arrays.
   */
  private void assertNull(Object obj) {
    assertEquals(null, obj);
  }
}