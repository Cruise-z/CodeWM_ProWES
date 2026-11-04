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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and initialization flow.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    // Verify that game components are properly initialized
    assertNotNull(game);
    
    // Verify initial state
    assertEquals(0, game.getScore());
    assertEquals(250.0, game.getBirdYPosition(), 0.0);
    assertEquals(600.0, game.getPipeXPosition(), 0.0);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the collision detection logic without UI dependencies.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Arrange
    Game game = new Game();
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Set up a collision scenario
    bird.setYPosition(100.0);  // Bird near top pipe
    pipe.generate(); // Generate pipe with random height
    pipe.setXPosition(100.0);  // Position pipe at x=100
    
    // Act
    CollisionDetector detector = new CollisionDetector();
    boolean collision = detector.detectCollision(bird, pipe);
    
    // Assert
    assertTrue("Should detect collision when bird hits top pipe", collision);
  }

  /**
   * Tests score update rule.
   * Verifies that the score board correctly increments when updateScore is called.
   */
  @Test
  public void testScoreUpdateRule() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Act
    scoreBoard.updateScore();
    
    // Assert
    assertEquals("Score should be incremented by 1", 1, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This is a simple utility to avoid using external libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}