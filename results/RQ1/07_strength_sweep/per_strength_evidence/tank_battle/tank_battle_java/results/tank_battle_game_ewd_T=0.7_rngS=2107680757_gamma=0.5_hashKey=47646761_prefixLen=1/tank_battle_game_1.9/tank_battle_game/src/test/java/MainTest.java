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
  public void testGameInitializationAndRun() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game can be run without throwing exceptions
    assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
  }

  /**
   * Tests the core rule of bullet movement.
   * Verifies that bullets move correctly when their move() method is called.
   */
  @Test
  public void testBulletMovement() {
    // Create a bullet at position (100, 100)
    Bullet bullet = new Bullet(100, 100);
    
    // Store initial position
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Verify the bullet moved correctly (should move right by 15 units)
    assertEquals(initialX + 15, bullet.getX(), "Bullet should move 15 units to the right");
    assertEquals(initialY, bullet.getY(), "Bullet should not move vertically");
  }

  /**
   * Tests the core rule of tank movement.
   * Verifies that tanks move correctly when their move() method is called.
   */
  @Test
  public void testTankMovement() {
    // Create a tank at position (100, 100)
    Tank tank = new Tank(100, 100);
    
    // Store initial position
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Verify the tank moved correctly (should move right by 10 units)
    assertEquals(initialX + 10, tank.getX(), "Tank should move 10 units to the right");
    assertEquals(initialY, tank.getY(), "Tank should not move vertically");
  }

  /**
   * Tests the core rule of collision detection between bullet and tank.
   * Verifies that collision detection works for a simple case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a player tank and a bullet at the same position
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(100, 100);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test that no exception is thrown during collision detection
    assertDoesNotThrow(() -> 
        collisionDetector.detectCollisions(new Bullet[]{bullet}, new Tank[0], player),
        "Collision detection should not throw exceptions");
  }
}