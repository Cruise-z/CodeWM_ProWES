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
    // Note: We don't actually run the full game loop here to avoid timing issues
    // Instead, we verify the game components are properly initialized
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    CollisionDetector collisionDetector = game.getCollisionDetector();
    ScoreBoard scoreBoard = game.getScoreBoard();

    // Then: All components are properly initialized
    assertTrue(bird != null, "Bird should be initialized");
    assertTrue(pipe != null, "Pipe should be initialized");
    assertTrue(collisionDetector != null, "CollisionDetector should be initialized");
    assertTrue(scoreBoard != null, "ScoreBoard should be initialized");
  }

  /**
   * Tests a simple collision detection scenario.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Given: A bird and pipe that are close enough to collide
    Bird bird = new Bird(100, 250, 0.5, -8.0);
    Pipe pipe = new Pipe(120, 150, 3, 300, 50);

    // When: Collision detection is performed
    CollisionDetector detector = new CollisionDetector();
    boolean collision = detector.detectCollision(bird, pipe);

    // Then: Collision should be detected
    assertTrue(collision, "Bird and pipe should collide");
  }

  /**
   * Tests that score updates correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Given: A score board and a pipe that has been passed
    ScoreBoard scoreBoard = new ScoreBoard();
    Pipe pipe = new Pipe();
    pipe.setPassed(true);

    // When: The bird passes the pipe
    scoreBoard.updateScore();

    // Then: Score should increase
    assertEquals(1, scoreBoard.getScore(), "Score should be 1 after passing one pipe");
    assertEquals(1, scoreBoard.getMaxScore(), "Max score should also be 1");
  }
}