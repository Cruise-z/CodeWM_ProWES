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

package com.example.flappybird;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test validates basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Arrange
    Game game = new Game();

    // Act & Assert
    // Verify that the game can be created without throwing exceptions
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
    assertNotNull(game.getCollisionDetector());
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Arrange
    Game game = new Game();
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Position the bird and pipe in a way that should cause collision
    // Place bird at the same x position as pipe, but above the top pipe
    bird = new Bird(); // Reset bird position to default
    bird.move(); // Apply one movement to get initial y position
    
    // Place pipe at x=100, top pipe height 100, gap 150, so bottom pipe starts at 250
    pipe = new Pipe();
    pipe.setX(100); // Set x position to match bird
    pipe.setTopPipeHeight(100);
    pipe.setBottomPipeHeight(350);
    
    // Act
    boolean collisionDetected = collisionDetector.detectCollision(bird, pipe);

    // Assert
    assertTrue("Collision should be detected when bird is within pipe bounds", collisionDetected);
  }

  /**
   * Tests that the score updates correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdateWhenPassingPipe() {
    // Arrange
    Game game = new Game();
    Pipe pipe = game.getPipe();
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Reset pipe to ensure it's in a known state
    pipe = new Pipe();
    pipe.generate(); // Generate new random pipe heights
    
    // Make sure pipe is positioned so bird can pass it
    pipe.setX(50); // Position pipe to the left of default bird position
    
    // Act
    // Simulate bird passing the pipe
    boolean passed = pipe.hasPassedBird(100); // Bird x position is at 100 (default)
    
    // Update score if passed
    if (passed) {
      scoreBoard.updateScore();
    }
    
    // Assert
    assertEquals("Score should be incremented by 1 after passing a pipe", 1, scoreBoard.getScore());
  }

  /**
   * Helper method to verify object is not null.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}