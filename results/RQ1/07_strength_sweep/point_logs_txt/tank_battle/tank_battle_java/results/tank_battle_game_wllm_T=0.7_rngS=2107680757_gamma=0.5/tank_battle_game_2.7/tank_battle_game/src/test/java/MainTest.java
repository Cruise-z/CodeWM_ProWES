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
  public void testGameInitializationAndBasicRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue(game instanceof Game);
    assertEquals(3, game.getEnemies().length);
  }

  /**
   * Tests the core rule: bullet movement and collision detection.
   * This test verifies one small core rule functionality.
   */
  @Test
  public void testBulletMovementAndCollision() {
    // Create a simple scenario for testing
    Tank player = new Tank(100, 100);
    Bullet bullet = player.fire();
    
    // Verify bullet is created at correct position
    assertEquals(100, bullet.getX());
    assertEquals(100, bullet.getY());
    
    // Move the bullet
    bullet.move();
    
    // Verify bullet moved correctly
    assertEquals(100, bullet.getX());
    assertEquals(85, bullet.getY());
    
    // Create an enemy tank at the same position as the bullet
    Tank enemy = new Tank(100, 85);
    
    // Test collision detection (this uses the core rule)
    CollisionDetector detector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create bullet array with our test bullet
    Bullet[] bullets = {bullet};
    Tank[] enemies = {enemy};
    
    // Call collision detection
    detector.detectCollisions(bullets, enemies, player, scoreBoard);
    
    // Verify that the enemy's health was reduced
    assertEquals(90, enemy.getHealth());
    
    // Verify score was updated
    assertEquals(10, scoreBoard.getScore());
  }
}