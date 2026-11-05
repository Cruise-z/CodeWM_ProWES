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
    assertNotNull(game);
    
    // Test that we can call flap method without exception
    assertDoesNotThrow(() -> game.flap());
    
    // Test that we can get score without exception
    assertDoesNotThrow(() -> game.getScore());
  }

  /**
   * Tests the core rule of collision detection with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird(100, 300, 1, -10);
    Pipe pipe = new Pipe(150, 150, 3, 300, 50);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird is above the gap)
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision with top pipe
    bird = new Bird(100, 50, 1, -10); // Move bird up
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision with bottom pipe
    bird = new Bird(100, 400, 1, -10); // Move bird down
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests that the score board correctly updates and resets.
   */
  @Test
  public void testScoreBoardFunctionality() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    assertEquals(2, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    assertEquals(0, scoreBoard.getScore());
  }
}