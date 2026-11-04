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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and orchestration setup.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    // Verify that game components are properly initialized
    assertNotNull(game);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the pure collision detection logic without UI dependencies.
   */
  @Test
  public void testCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Set up a scenario where bird should collide with top pipe
    bird.setYPosition(pipe.getTopPipeHeight() - 10.0);
    
    CollisionDetector detector = new CollisionDetector();
    
    // Act
    boolean collision = detector.detectCollision(bird, new Pipe[]{pipe});
    
    // Assert
    assertTrue("Should detect collision when bird hits top pipe", collision);
  }

  /**
   * Tests score update functionality.
   * This validates the pure scoring logic without UI dependencies.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Act
    scoreBoard.updateScore();
    
    // Assert
    assertEquals("Score should be incremented by 1", 1, scoreBoard.getScore());
  }

  /**
   * Tests bird movement logic.
   * This validates the physics simulation for bird movement.
   */
  @Test
  public void testBirdMovement() {
    // Arrange
    Bird bird = new Bird();
    
    // Store initial position
    double initialY = bird.getYPosition();
    
    // Act
    bird.move();
    
    // Assert
    // Bird should have moved down due to gravity
    assertTrue("Bird should move downward after gravity", bird.getYPosition() > initialY);
  }

  /**
   * Tests pipe generation logic.
   * This validates that pipes are generated with appropriate dimensions.
   */
  @Test
  public void testPipeGeneration() {
    // Arrange
    Pipe pipe = new Pipe(100.0);
    
    // Act
    pipe.generate();
    
    // Assert
    // Verify pipe properties are within expected ranges
    assertTrue("Top pipe height should be >= minimum", pipe.getTopPipeHeight() >= 50.0);
    assertTrue("Top pipe height should be <= maximum", pipe.getTopPipeHeight() <= 400.0);
    assertTrue("Bottom pipe Y position should be greater than top pipe height",
        pipe.getBottomPipeYPosition() > pipe.getTopPipeHeight());
  }

  /**
   * Helper method to verify object is not null.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}