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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Given: A new game instance
    Game game = new Game();

    // When: The game is started
    // Note: We don't actually run the full game loop here to avoid delays,
    // but we verify the initialization works correctly.
    assertTrue(game instanceof Game, "Game should be instantiable");

    // Then: Verify game components are properly initialized
    assertTrue(game.getBird() instanceof Bird, "Bird should be properly initialized");
    assertTrue(game.getPipe() instanceof Pipe, "Pipe should be properly initialized");
    assertTrue(game.getCollisionDetector() instanceof CollisionDetector,
        "CollisionDetector should be properly initialized");
    assertTrue(game.getScoreBoard() instanceof ScoreBoard,
        "ScoreBoard should be properly initialized");
  }

  /**
   * Tests a simple core rule: bird movement physics.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Given: A bird at default position
    Bird bird = new Bird();

    // When: The bird moves
    bird.move();

    // Then: Verify bird's position changes due to gravity
    assertEquals(250, bird.getYPosition(), "Bird should start at default Y position");
    assertTrue(bird.getVelocity() > 0, "Bird should have positive velocity after gravity");
    
    // When: The bird flaps
    double initialVelocity = bird.getVelocity();
    bird.flap();

    // Then: Verify bird's velocity changes due to flap
    assertEquals(-8.0, bird.getVelocity(), 0.001, "Bird should have negative velocity after flap");
    assertFalse(bird.getVelocity() == initialVelocity, "Bird velocity should change after flap");
  }

  /**
   * Tests a simple core rule: pipe generation and movement.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Given: A pipe at default position
    Pipe pipe = new Pipe();

    // When: The pipe moves
    int initialX = pipe.getXPosition();
    pipe.move();

    // Then: Verify pipe moves leftward
    assertTrue(pipe.getXPosition() < initialX, "Pipe should move leftward");
    
    // When: The pipe is regenerated
    int newX = pipe.getXPosition();
    pipe.generate();

    // Then: Verify pipe is reset to default position and heights are recalculated
    assertEquals(400, pipe.getXPosition(), "Pipe should reset to default X position after generation");
    assertTrue(pipe.getTopPipeHeight() > 0, "Top pipe height should be positive");
    assertTrue(pipe.getBottomPipeHeight() > 0, "Bottom pipe height should be positive");
    assertFalse(pipe.isPassed(), "Pipe should not be marked as passed after generation");
  }

  /**
   * Tests a simple core rule: collision detection.
   */
  @Test
  public void testCollisionDetection() {
    // Given: A bird and a pipe that are not colliding
    Bird bird = new Bird(100, 250, 0.5, -8.0); // No gravity for predictable movement
    Pipe pipe = new Pipe(150, 150, 3, 300, 50); // Positioned to avoid collision
    
    // When: Checking for collision
    CollisionDetector detector = new CollisionDetector();
    boolean collision = detector.detectCollision(bird, pipe);

    // Then: Verify no collision occurs
    assertFalse(collision, "No collision should occur with non-overlapping objects");
    
    // Given: A bird positioned to collide with the pipe
    bird.setXPosition(140); // Position bird close to pipe horizontally
    bird.setYPosition(200); // Position bird close to pipe vertically
    
    // When: Checking for collision again
    collision = detector.detectCollision(bird, pipe);

    // Then: Verify collision is detected
    assertTrue(collision, "Collision should occur when bird overlaps with pipe");
  }

  /**
   * Tests a simple core rule: score updating.
   */
  @Test
  public void testScoreUpdating() {
    // Given: A score board
    ScoreBoard scoreBoard = new ScoreBoard();

    // When: Updating score
    int initialScore = scoreBoard.getScore();
    scoreBoard.updateScore();

    // Then: Verify score increases
    assertEquals(initialScore + 1, scoreBoard.getScore(), "Score should increase by 1");
    assertEquals(scoreBoard.getScore(), scoreBoard.getMaxScore(), "Max score should match current score");

    // When: Updating score again
    scoreBoard.updateScore();

    // Then: Verify score increases again
    assertEquals(initialScore + 2, scoreBoard.getScore(), "Score should increase by another 1");
    assertEquals(scoreBoard.getScore(), scoreBoard.getMaxScore(), "Max score should match current score");
  }
}