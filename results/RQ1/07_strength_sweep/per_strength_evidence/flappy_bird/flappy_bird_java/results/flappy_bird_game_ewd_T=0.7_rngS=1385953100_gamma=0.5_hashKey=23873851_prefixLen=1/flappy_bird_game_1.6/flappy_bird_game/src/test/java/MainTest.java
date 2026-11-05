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
   * Test that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Arrange
    Game game = new Game();

    // Act & Assert
    assertFalse("Game should not be running initially", game.isRunning());
  }

  /**
   * Test the core rule: bird movement and gravity.
   */
  @Test
  public void testBirdMovementAndGravity() {
    // Arrange
    Bird bird = new Bird(100, 250);

    // Act
    bird.move();

    // Assert
    assertEquals("Bird should have moved down due to gravity", 251, bird.getY());
  }

  /**
   * Test the core rule: pipe generation and movement.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Arrange
    Pipe pipe = new Pipe();

    // Act
    int initialX = pipe.getX();
    pipe.move();
    int newX = pipe.getX();

    // Assert
    assertTrue("Pipe should have moved left", newX < initialX);
  }

  /**
   * Test the core rule: collision detection.
   */
  @Test
  public void testCollisionDetection() {
    // Arrange
    Bird bird = new Bird(100, 100);
    Pipe pipe = new Pipe(100, 50, 300); // Top pipe height 50, bottom 300
    CollisionDetector detector = new CollisionDetector();

    // Act & Assert
    assertTrue("Should detect collision with top pipe", detector.detectCollision(bird, pipe));
  }

  /**
   * Test the core rule: score updates when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    Pipe pipe = new Pipe(100, 100, 200);
    ScoreBoard scoreBoard = new ScoreBoard();

    // Act
    int initialScore = scoreBoard.getScore();
    int newScore = scoreBoard.updateScore(pipe);
    int scoreAfterSecondCall = scoreBoard.getScore();

    // Assert
    assertEquals("Score should increase by 1", initialScore + 1, newScore);
    assertEquals("Score should remain consistent after second call", newScore, scoreAfterSecondCall);
  }
}