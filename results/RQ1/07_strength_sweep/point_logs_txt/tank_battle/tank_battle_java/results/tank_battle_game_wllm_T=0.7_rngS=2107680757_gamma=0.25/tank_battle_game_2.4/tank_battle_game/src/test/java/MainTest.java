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
   * Tests basic runtime wiring by ensuring the game can be instantiated and run without exceptions.
   */
  @Test
  public void testGameInitializationAndExecution() {
    // Create a new game instance - this tests the basic runtime wiring
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that all game entities are initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemy tanks array should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    
    // Test that the game can be run without throwing exceptions
    // This simulates the game loop execution
    try {
      game.run();
    } catch (Exception e) {
      // If an exception occurs, fail the test
      assertTrue(false, "Game should run without exceptions: " + e.getMessage());
    }
  }

  /**
   * Tests one small core rule: collision detection between a bullet and a tank.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance to access the collision detector
    Game game = new Game();
    
    // Create a bullet at the same position as the player tank
    // This should result in a collision
    Tank player = game.getPlayer();
    Bullet bullet = new Bullet(player.getX(), player.getY());
    
    // Add the bullet to the game's bullet array
    game.getBullets()[0] = bullet;
    
    // Get the collision detector
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Perform collision detection
    collisionDetector.detectCollisions(game);
    
    // Verify that the player's health was reduced due to collision
    int expectedHealth = player.getHealth() - 10;
    assertEquals(expectedHealth, player.getHealth(), 
        "Player health should be reduced by 10 due to collision");
  }
}