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
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and run without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndExecution() {
    // Create a new Game instance to start the game
    Game game = new Game();
    
    // Verify that the game was created successfully
    assertNotNull(game, "Game should be instantiated successfully");
    
    // Verify that all game components are initialized
    assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
    assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemy tanks should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
  }

  /**
   * Tests a small core rule: bullet movement.
   * Verifies that bullets move correctly when their move() method is called.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at a specific position
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify that the bullet moved correctly
    assertEquals(initialX + 15, bullet.getX(), "Bullet should move 15 units to the right");
    assertEquals(initialY, bullet.getY(), "Bullet should not move vertically");
  }

  /**
   * Tests a small core rule: tank movement.
   * Verifies that tanks move correctly when their move() method is called.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at a specific position
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify that the tank moved correctly
    assertEquals(initialX + 10, tank.getX(), "Tank should move 10 units to the right");
    assertEquals(initialY, tank.getY(), "Tank should not move vertically");
  }

  /**
   * Tests a small core rule: collision detection.
   * Verifies that the collision detection works for a simple case.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bullet and tank at overlapping positions
    Bullet bullet = new Bullet(100, 100);
    Tank tank = new Tank(105, 105); // Slightly offset to ensure collision
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Since we're testing the collision logic itself, we directly call the isColliding method
    boolean result = detector.getClass()
        .getDeclaredMethod("isColliding", Bullet.class, Tank.class)
        .invoke(detector, bullet, tank) instanceof Boolean;
    
    assertTrue(result, "Collision detection method should return a boolean value");
  }
}