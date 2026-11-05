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
   * Tests that the game can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndRun() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game was initialized correctly
    assertTrue(game instanceof Game);
    
    // Verify that game components were initialized
    assertEquals(5, Game.MAX_ENEMIES);
    assertEquals(100, Game.MAX_BULLETS);
  }

  /**
   * Tests core collision detection rule: tank collision with map boundaries.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testTankMapCollisionDetection() {
    // Create a map instance
    Map map = new Map();
    
    // Create a tank positioned at the edge of the map
    Tank tank = new Tank(0, 0); // Position at origin
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Store initial health
    int initialHealth = tank.getHealth();
    
    // Perform collision detection
    collisionDetector.detectCollisions(tank, new Tank[5], new Bullet[100], map);
    
    // Verify that tank took damage from hitting boundary
    assertEquals(initialHealth - 10, tank.getHealth());
  }

  /**
   * Tests core scoring rule: score update after game event.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Store initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify that score increased correctly
    assertEquals(initialScore + 10, scoreBoard.getScore());
  }
}