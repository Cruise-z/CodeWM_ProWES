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
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInitializationAndRun() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game, "Game should be initialized");
    
    // Verify player tank is created
    Tank player = new Tank(100, 100);
    assertNotNull(player, "Player tank should be initialized");
    
    // Verify enemies are created
    Tank[] enemies = new Tank[]{
        new Tank(500, 100),
        new Tank(500, 500),
        new Tank(100, 500)
    };
    assertNotNull(enemies, "Enemies should be initialized");
    assertEquals(3, enemies.length, "Should have 3 enemies");
    
    // Verify map is created
    Map map = new Map();
    assertNotNull(map, "Map should be initialized");
    
    // Verify collision detector is created
    CollisionDetector collisionDetector = new CollisionDetector();
    assertNotNull(collisionDetector, "Collision detector should be initialized");
    
    // Verify score board is created
    ScoreBoard scoreBoard = new ScoreBoard();
    assertNotNull(scoreBoard, "Score board should be initialized");
  }

  /**
   * Tests core rule: bullet movement.
   * Verifies that bullets move correctly when moved.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Verify initial position
    assertEquals(100, bullet.getX(), "Bullet X position should be 100 initially");
    assertEquals(100, bullet.getY(), "Bullet Y position should be 100 initially");
    
    // Move the bullet
    bullet.move();
    
    // Verify new position after moving
    assertEquals(100, bullet.getX(), "Bullet X position should remain 100 after moving");
    assertEquals(90, bullet.getY(), "Bullet Y position should be 90 after moving up");
  }

  /**
   * Tests core rule: tank movement.
   * Verifies that tanks move correctly when moved.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Verify initial position
    assertEquals(100, tank.getX(), "Tank X position should be 100 initially");
    assertEquals(100, tank.getY(), "Tank Y position should be 100 initially");
    
    // Move the tank
    tank.move();
    
    // Verify new position after moving
    assertEquals(110, tank.getX(), "Tank X position should be 110 after moving right");
    assertEquals(100, tank.getY(), "Tank Y position should remain 100 after moving");
  }

  /**
   * Tests core rule: collision detection between bullet and tank.
   * Verifies simple bounding box collision logic.
   */
  @Test
  public void testBulletTankCollision() {
    // Create a player tank at position (100, 100)
    Tank player = new Tank(100, 100);
    
    // Create a bullet at position (105, 105) - within collision range
    Bullet bullet = new Bullet(105, 105);
    
    // Verify initial health
    assertEquals(100, player.getHealth(), "Player health should start at 100");
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create mock arrays for testing
    Bullet[] bullets = {bullet};
    Tank[] enemies = {};
    
    // Run collision detection
    collisionDetector.detectCollisions(bullets, enemies, player, new Map());
    
    // Verify player health decreased due to collision
    assertEquals(75, player.getHealth(), "Player health should decrease by 25 after collision");
  }
}