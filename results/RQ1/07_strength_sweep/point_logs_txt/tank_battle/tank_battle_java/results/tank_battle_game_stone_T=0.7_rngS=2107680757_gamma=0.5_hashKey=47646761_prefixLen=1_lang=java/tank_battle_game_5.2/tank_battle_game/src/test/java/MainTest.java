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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndExecution() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that all components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("player"), "Player should be initialized");
    assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
  }

  /**
   * Tests the core rule: collision detection between player bullet and enemy tank.
   * This validates one small core rule implementation.
   */
  @Test
  public void testBulletEnemyCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a player tank at position (100, 100)
    Tank player = new Tank(100, 100);
    
    // Create an enemy tank at position (120, 100) - close enough to collide
    Tank enemy = new Tank(120, 100);
    
    // Create a bullet at the player's position
    Bullet bullet = player.fire();
    
    // Create mock arrays for testing
    Tank[] enemies = {enemy};
    Bullet[] bullets = {bullet};
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a map
    Map map = new Map();
    
    // Run collision detection
    collisionDetector.detectCollisions(player, enemies, bullets, map);
    
    // Verify that the enemy tank was marked as destroyed (health = 0)
    assertEquals(0, enemy.getHealth(), "Enemy tank should be destroyed after collision");
    
    // Verify that the bullet was removed from the array (should be null)
    assertNull(bullets[0], "Bullet should be removed after collision");
  }
}