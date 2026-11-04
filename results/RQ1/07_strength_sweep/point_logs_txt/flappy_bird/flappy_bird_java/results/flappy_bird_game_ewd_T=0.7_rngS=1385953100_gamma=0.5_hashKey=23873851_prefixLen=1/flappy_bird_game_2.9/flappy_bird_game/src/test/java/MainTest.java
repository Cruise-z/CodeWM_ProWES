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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Arrange
    Game game = new Game();

    // Act & Assert - Should not throw any exceptions
    game.startGame();
  }

  /**
   * Test the basic bird movement functionality.
   */
  @Test
  public void testBirdMovement() {
    // Arrange
    Bird bird = new Bird();

    // Store initial position
    int initialY = bird.getYPosition();

    // Act
    bird.move();

    // Assert - Bird should have moved down due to gravity
    assertTrue("Bird should have moved down", bird.getYPosition() > initialY);
  }

  /**
   * Test the basic pipe generation and movement.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Arrange
    Pipe pipe = new Pipe();

    // Store initial position
    int initialX = pipe.getXPosition();

    // Act
    pipe.move();

    // Assert - Pipe should have moved left
    assertTrue("Pipe should have moved left", pipe.getXPosition() < initialX);
  }

  /**
   * Test collision detection with ground.
   */
  @Test
  public void testCollisionDetectionWithGround() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Move bird to ground level
    bird.setYPosition(0);

    // Act
    boolean collision = collisionDetector.detectCollision(bird, pipe);

    // Assert
    assertTrue("Should detect collision with ground", collision);
  }

  /**
   * Test score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();

    // Store initial score
    int initialScore = scoreBoard.getScore();

    // Act
    scoreBoard.updateScore();

    // Assert - Score should have increased
    assertEquals("Score should have increased by 1", initialScore + 1, scoreBoard.getScore());
  }
}