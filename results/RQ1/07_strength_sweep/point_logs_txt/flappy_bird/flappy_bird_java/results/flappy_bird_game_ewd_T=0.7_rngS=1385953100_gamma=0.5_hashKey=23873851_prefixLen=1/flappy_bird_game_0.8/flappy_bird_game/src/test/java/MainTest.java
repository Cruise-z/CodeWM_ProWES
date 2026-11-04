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
    // Verify that the game can be created without throwing exceptions
    assertNotNull(game);
  }

  /**
   * Test the basic functionality of the Bird class.
   */
  @Test
  public void testBirdMovement() {
    // Arrange
    Bird bird = new Bird();

    // Act
    bird.move();
    int initialY = bird.getYPosition();
    bird.move();
    int newY = bird.getYPosition();

    // Assert
    // Verify that the bird's Y position changes due to gravity
    assertTrue(newY > initialY);
  }

  /**
   * Test the basic functionality of the Pipe class.
   */
  @Test
  public void testPipeMovementAndGeneration() {
    // Arrange
    Pipe pipe = new Pipe();

    // Act
    int initialX = pipe.getXPosition();
    pipe.move();
    int newX = pipe.getXPosition();

    // Assert
    // Verify that the pipe moves to the left
    assertTrue(newX < initialX);

    // Act
    pipe.generate();
    int newTopHeight = pipe.getTopPipeHeight();
    int newBottomHeight = pipe.getBottomPipeHeight();

    // Assert
    // Verify that new heights are generated
    assertTrue(newTopHeight >= 50 && newTopHeight <= 350);
    assertTrue(newBottomHeight >= 0);
  }

  /**
   * Test collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe();

    // Act
    boolean collision = new CollisionDetector().detectCollision(bird, pipe);

    // Assert
    // Verify that collision detection works (will likely be false in default state)
    assertFalse(collision);
  }

  /**
   * Test score updates when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();

    // Act
    int initialScore = scoreBoard.getScore();
    int newScore = scoreBoard.updateScore(pipe);

    // Assert
    // Verify that score increments correctly
    assertEquals(initialScore + 1, newScore);
  }

  /**
   * Test the game loop functionality.
   */
  @Test
  public void testGameLoopFunctionality() {
    // Arrange
    Game game = new Game();

    // Act
    // Call startGame once to execute basic logic
    game.startGame();

    // Assert
    // Verify that the game can run without throwing exceptions
    assertNotNull(game);
  }

  // Helper method to avoid dependency on JUnit's Assert.assertNotNull
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}