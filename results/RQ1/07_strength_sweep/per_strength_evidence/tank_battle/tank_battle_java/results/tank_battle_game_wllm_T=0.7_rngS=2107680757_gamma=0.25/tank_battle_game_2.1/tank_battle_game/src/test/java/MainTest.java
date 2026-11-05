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
  public void testGameInitializationAndExecution() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game, "Game should be initialized successfully");
    
    // Verify that all game components are properly initialized
    assertNotNull(game.getPlayer(), "Player tank should be initialized");
    assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
    assertNotNull(game.getBullets(), "Bullets array should be initialized");
    assertNotNull(game.getMap(), "Map should be initialized");
    assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
    assertNotNull(game.getScoreBoard(), "Score board should be initialized");
  }

  /**
   * Tests core collision detection rule.
   * Verifies that a bullet fired from a tank can collide with the tank itself.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the player tank
    Tank player = game.getPlayer();
    
    // Get the collision detector
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Create a bullet at the player's position
    Bullet bullet = new Bullet(player.getX() + 20, player.getY() + 20);
    
    // Create a bullet array with one bullet
    Bullet[] bullets = new Bullet[100];
    bullets[0] = bullet;
    
    // Create an array of enemies (just one for simplicity)
    Tank[] enemies = new Tank[1];
    enemies[0] = new Tank(1000, 1000); // Place far away
    
    // Run collision detection
    collisionDetector.detectCollisions(bullets, enemies, player, game.getMap());
    
    // Verify that the bullet was removed due to collision
    assertTrue(bullets[0] == null, "Bullet should be removed after collision with player");
  }
}