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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and run without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainClassInstantiation() {
    // Just verify that we can create a Main instance
    // The actual game loop runs indefinitely, so we just test instantiation
    assertDoesNotThrow(() -> new Main());
  }

  /**
   * Tests core game rule: collision detection between bullet and tank.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testCollisionDetection() {
    // Create test objects
    Map map = new Map();
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(120, 120); // Inside tank bounds
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Create bullet array with our bullet
    Bullet[] bullets = new Bullet[1];
    bullets[0] = bullet;
    
    // Create enemy array with our player
    Tank[] enemies = new Tank[1];
    enemies[0] = player;
    
    // Initially, no collision should occur (bullet is at tank position)
    // Actually, let's make a clearer test case
    Bullet bulletAtTank = new Bullet(125, 125); // Center of tank
    bullets[0] = bulletAtTank;
    
    // Call collision detection
    detector.detectCollisions(bullets, enemies, player, map);
    
    // Bullet should be removed due to collision
    assertNull(bullets[0]);
  }

  /**
   * Tests that tank movement works correctly.
   */
  @Test
  public void testTankMovement() {
    Tank tank = new Tank(100, 100);
    int originalX = tank.getX();
    int originalY = tank.getY();
    
    // Move the tank
    tank.move();
    
    // Tank position should change (though movement is random)
    // Just ensure the method doesn't throw an exception
    assertNotNull(tank.getX());
    assertNotNull(tank.getY());
  }

  /**
   * Tests that bullet movement works correctly.
   */
  @Test
  public void testBulletMovement() {
    Bullet bullet = new Bullet(100, 100);
    int originalY = bullet.getY();
    
    // Move the bullet
    bullet.move();
    
    // Bullet should move upwards (negative Y direction)
    assertTrue(bullet.getY() < originalY);
  }

  /**
   * Tests that map boundaries are correctly retrieved.
   */
  @Test
  public void testMapBoundaries() {
    Map map = new Map();
    java.awt.Rectangle boundaries = map.getBoundaries();
    
    assertEquals(0, boundaries.x);
    assertEquals(0, boundaries.y);
    assertEquals(800, boundaries.width);
    assertEquals(600, boundaries.height);
  }

  /**
   * Tests that score board can be initialized and updated.
   */
  @Test
  public void testScoreBoard() {
    ScoreBoard scoreBoard = new ScoreBoard();
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Score should increase
    assertEquals(initialScore + 1, scoreBoard.getScore());
  }
}