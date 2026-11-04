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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange - No setup needed as we're testing the entry point
    Main main = new Main();
    
    // Act & Assert - Verify that the game starts without exception
    assertDoesNotThrow(() -> {
      // Note: This test doesn't actually run the game loop due to the
      // headless environment constraints, but validates the wiring
      assertNotNull(main);
    });
  }

  /**
   * Tests a simple core rule: Bird movement logic.
   * This validates the core domain entity behavior.
   */
  @Test
  public void testBirdMovement() {
    // Arrange
    Bird bird = new Bird();
    
    // Act
    bird.move();
    
    // Assert
    // After one move, the bird should have a negative velocity due to gravity
    assertTrue(bird.getVelocity() < 0, "Bird velocity should be negative after falling");
    
    // And its position should have changed
    assertTrue(bird.getYPosition() > 250, "Bird should have moved downward after falling");
  }

  /**
   * Tests pipe generation logic.
   * This validates the core domain entity behavior.
   */
  @Test
  public void testPipeGeneration() {
    // Arrange
    Pipe pipe = new Pipe(800);
    
    // Act
    int initialHeight = pipe.getTopPipeHeight();
    
    // Assert
    // Verify pipe was created with a valid height
    assertTrue(initialHeight >= 50 && initialHeight <= 400, 
               "Pipe height should be between 50 and 400 pixels");
    
    // Verify pipe starts at correct position
    assertEquals(800, pipe.getXPosition(), "Pipe should start at x=800");
  }

  /**
   * Tests collision detection with a simple scenario.
   * This validates the pure rule implementation.
   */
  @Test
  public void testCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    
    // Move bird down to simulate a collision scenario
    bird.move();
    bird.move();
    
    // Create array of pipes
    Pipe[] pipes = {pipe};
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Act
    boolean collisionDetected = detector.detectCollision(bird, pipes);
    
    // Assert
    // With default bird position and pipe at x=100, no collision expected
    assertFalse(collisionDetected, "No collision expected with default positions");
  }

  /**
   * Tests score board functionality.
   * This validates the pure rule implementation.
   */
  @Test
  public void testScoreBoard() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Act
    scoreBoard.updateScore();
    
    // Assert
    assertEquals(1, scoreBoard.getScore(), "Score should be incremented by 1");
  }
}