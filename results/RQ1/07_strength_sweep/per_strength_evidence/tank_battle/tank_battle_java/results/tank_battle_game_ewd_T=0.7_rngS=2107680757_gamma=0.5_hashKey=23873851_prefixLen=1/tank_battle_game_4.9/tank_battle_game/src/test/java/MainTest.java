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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Protocol test for the tank game. This test ensures basic runtime wiring
 * and covers one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be called without throwing exceptions.
   */
  @Test
  public void testMainEntry() {
    // This test ensures the runtime wiring works correctly
    // It doesn't actually test game logic, but verifies the basic setup
    assertNotNull("Game should be instantiated successfully", new Game());
  }

  /**
   * Tests the basic tank movement functionality.
   */
  @Test
  public void testTankMovement() {
    Tank tank = new Tank(100, 100);
    int initialX = tank.getX();
    int initialY = tank.getY();
    
    tank.move();
    
    assertEquals("Tank X position should increase by speed", 
                 initialX + Tank.SPEED, tank.getX());
    assertEquals("Tank Y position should remain unchanged", 
                 initialY, tank.getY());
  }

  /**
   * Tests the basic bullet movement functionality.
   */
  @Test
  public void testBulletMovement() {
    Bullet bullet = new Bullet(100, 100);
    int initialX = bullet.getX();
    int initialY = bullet.getY();
    
    bullet.move();
    
    assertEquals("Bullet X position should increase by speed", 
                 initialX + Bullet.SPEED, bullet.getX());
    assertEquals("Bullet Y position should remain unchanged", 
                 initialY, bullet.getY());
  }

  /**
   * Tests that the collision detector can be instantiated and called.
   */
  @Test
  public void testCollisionDetection() {
    Tank player = new Tank(100, 100);
    Tank[] enemies = {new Tank(200, 100)};
    Bullet[] bullets = {new Bullet(150, 100)};
    Map map = new Map();
    
    CollisionDetector detector = new CollisionDetector();
    assertNotNull("CollisionDetector should be instantiated successfully", detector);
    
    // This test mainly ensures the basic structure works
    // Actual collision detection logic is tested in more detail elsewhere
    assertEquals("Should handle basic collision detection setup",
                 0, detector.detectCollisions(player, enemies, bullets, map).size());
  }

  /**
   * Tests the basic score board functionality.
   */
  @Test
  public void testScoreBoard() {
    ScoreBoard scoreboard = new ScoreBoard();
    assertEquals("Initial score should be zero", 0, scoreboard.getScore());
    
    // Test updating score with a simple event
    // Note: This is a simplified test - full scoring logic is tested elsewhere
    scoreboard.updateScore(java.util.Collections.emptyList());
    assertEquals("Score should remain zero after empty update", 0, scoreboard.getScore());
  }
}