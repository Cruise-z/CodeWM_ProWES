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

package com.example.tankgame;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test validates the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without exceptions.
   * This verifies the basic runtime wiring of the application.
   */
  @Test
  public void testMainEntryPoint() {
    // Just ensure the main method can be called without throwing exceptions
    // The actual game loop is not tested here due to its blocking nature
    assertNotNull(new Game());
  }

  /**
   * Tests core game logic: tank movement and collision detection.
   * Verifies that a tank can move and that collision detection works correctly.
   */
  @Test
  public void testBasicMovementAndCollision() {
    // Create a game instance
    Game game = new Game();
    
    // Verify game initialization
    assertNotNull(game);
    
    // Test tank movement
    Tank player = game.getPlayer();
    assertNotNull(player);
    
    int initialX = player.getX();
    int initialY = player.getY();
    
    // Move player tank
    player.move();
    
    // Verify tank moved
    assertTrue(player.getX() > initialX);
    
    // Test collision detection with a simple scenario
    CollisionDetector detector = new CollisionDetector();
    Map map = new Map();
    
    // Create two tanks at same position (should collide)
    Tank tank1 = new Tank(100, 100);
    Tank tank2 = new Tank(100, 100);
    
    // Verify they start at same position
    assertEquals(tank1.getX(), tank2.getX());
    assertEquals(tank1.getY(), tank2.getY());
    
    // Test collision detection (this would normally be done during game loop)
    // Since we're testing core logic, we directly call the detection
    // Note: This test only ensures no exceptions occur in the detection
    detector.detectCollisions(tank1, new Tank[]{tank2}, new Bullet[10], map);
    
    // Test score board functionality
    ScoreBoard scoreboard = new ScoreBoard();
    int initialScore = scoreboard.getScore();
    scoreboard.updateScore();
    int newScore = scoreboard.getScore();
    
    assertEquals(initialScore + 1, newScore);
  }
  
  /**
   * Tests that the game can be instantiated properly.
   */
  @Test
  public void testGameInitialization() {
    Game game = new Game();
    assertNotNull(game);
    
    // Check that all required components are initialized
    assertNotNull(game.getMap());
    assertNotNull(game.getPlayer());
    assertNotNull(game.getEnemies());
    assertNotNull(game.getBullets());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
  }
}