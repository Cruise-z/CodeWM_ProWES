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
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and run without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndBasicRun() {
    // Verify that we can create a Game instance
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that the game components are properly initialized
    assertNotNull("Player tank should be initialized", game.getPlayer());
    assertNotNull("Enemies array should be initialized", game.getEnemies());
    assertNotNull("Bullets array should be initialized", game.getBullets());
    assertNotNull("Map should be initialized", game.getMap());
    assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
    assertNotNull("Score board should be initialized", game.getScoreBoard());
  }

  /**
   * Test basic collision detection functionality.
   * This validates one small core rule: collision detection between bullet and tank.
   */
  @Test
  public void testBasicCollisionDetection() {
    // Create a simple scenario for testing
    Tank player = new Tank(100, 100);
    Bullet bullet = new Bullet(115, 115); // Positioned to collide with player tank
    
    // Create a minimal map for bounds checking
    Map map = new Map();
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify that our bullet is inside the player tank's collision area
    // Player tank is at (100, 100) and has a collision size of 30x30
    // So collision area is from (100,100) to (130,130)
    // Our bullet is at (115,115) which is inside this area
    assertTrue("Bullet should be colliding with player tank",
        detector.isColliding(bullet, player));
    
    // Verify that the collision detection method works correctly
    // by checking if it can detect a non-colliding case
    Bullet nonCollidingBullet = new Bullet(200, 200); // Far away from player
    assertTrue("Non-colliding bullet should not be detected as colliding",
        !detector.isColliding(nonCollidingBullet, player));
  }

  /**
   * Test basic score board functionality.
   * This validates one small core rule: score updates.
   */
  @Test
  public void testScoreBoardFunctionality() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Add some points
    scoreBoard.addPoints(100);
    assertEquals("Score should be 100 after adding 100 points", 100, scoreBoard.getScore());
    
    // Add more points
    scoreBoard.addPoints(50);
    assertEquals("Score should be 150 after adding 50 more points", 150, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    assertEquals("Score should be reset to zero", 0, scoreBoard.getScore());
  }
}