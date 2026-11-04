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
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInstantiationAndBasicRun() {
    // Verify that Game can be instantiated without exception
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that all core entities are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Tests a small core rule: collision detection between bullet and tank.
   * This validates the collision detection logic works correctly for a simple case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a simple game scenario
    Game game = new Game();
    
    // Get the player tank and a bullet
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add the bullet to the game
    game.getBullets()[0] = bullet;
    
    // Verify initial state
    assertEquals("Player health should be 100", 100, player.getHealth());
    
    // Run collision detection
    game.getCollisionDetector().detectCollisions(game);
    
    // Verify that bullet was removed due to collision
    assertNull("Bullet should be removed after collision", game.getBullets()[0]);
    
    // Verify that player health was reduced
    assertEquals("Player health should be reduced by 10", 90, player.getHealth());
  }

  /**
   * Tests that the game can run for a few iterations without errors.
   * This validates the basic game loop functionality.
   */
  @Test
  public void testGameRunIteration() {
    Game game = new Game();
    
    // Run a few iterations of the game loop
    for (int i = 0; i < 3; i++) {
      // This should not throw any exceptions
      game.run(); // Note: run() currently does a simple loop, so this is safe
    }
    
    // Verify that the game still exists and is functional
    assertNotNull("Game should still be valid after running", game);
  }
}