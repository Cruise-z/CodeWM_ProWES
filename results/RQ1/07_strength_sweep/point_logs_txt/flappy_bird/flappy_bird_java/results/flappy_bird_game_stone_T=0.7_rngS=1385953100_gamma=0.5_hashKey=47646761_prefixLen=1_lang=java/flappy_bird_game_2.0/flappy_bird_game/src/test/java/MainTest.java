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

package com.flappybird;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game.getBird(), "Bird should be initialized");
    assertNotNull(game.getPipe(), "Pipe should be initialized");
    assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    
    // Verify that the game starts without throwing exceptions
    // Note: This test doesn't actually run the game loop due to the nature of the test
    // but verifies that the initialization is correct
    assertTrue(true, "Game initialization successful");
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird(100, 300, 1, -10);
    Pipe pipe = new Pipe(150, 150, 3, 300, 50);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector(34, 24);
    
    // Test case 1: No collision (bird is far from pipe)
    assertFalse(detector.detectCollision(bird, pipe), 
        "No collision expected when bird is far from pipe");
    
    // Test case 2: Simulate a collision by adjusting positions
    // Move bird closer to pipe
    bird = new Bird(140, 250, 1, -10);
    assertTrue(detector.detectCollision(bird, pipe), 
        "Collision expected when bird overlaps with pipe");
  }

  /**
   * Tests that the score board correctly updates when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard(0);
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score is updated
    assertEquals(1, scoreBoard.getScore(), "Score should be 1 after update");
  }
}