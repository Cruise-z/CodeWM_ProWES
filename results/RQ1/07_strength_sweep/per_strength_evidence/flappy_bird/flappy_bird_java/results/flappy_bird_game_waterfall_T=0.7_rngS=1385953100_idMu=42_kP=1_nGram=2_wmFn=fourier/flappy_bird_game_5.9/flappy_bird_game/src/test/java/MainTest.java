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
   * Tests that the game can be initialized and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Given - Create a new game instance
    Game game = new Game();

    // When - We start the game (this should not throw any exceptions)
    // Note: In a real test environment, we would need to mock or simulate the game loop
    // For now, we're just checking that initialization works correctly
    
    // Then - Verify that game components were created properly
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This test ensures that collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Given - Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // When - Set up a scenario where there should be no collision
    // Position bird away from the pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    pipe.setXPosition(200); // Move pipe further right
    bird.setXPosition(100); // Position bird to the left of pipe

    // Then - Verify no collision occurs
    assertFalse(collisionDetector.detectCollision(bird, pipe));

    // When - Set up a scenario where there should be a collision
    // Move bird into pipe's x-range and position it to collide
    bird.setXPosition(130); // Position bird such that it overlaps with pipe's x-range
    bird.setYPosition(200); // Position bird such that it collides with top pipe

    // Then - Verify collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests a small core rule: scoring when bird passes a pipe.
   * This test ensures that score updating works as expected.
   */
  @Test
  public void testScoreUpdateRule() {
    // Given - Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();

    // When - Bird passes a pipe (set pipe as passed)
    pipe.setPassed(); // Mark pipe as passed
    scoreBoard.updateScore(); // Update score after passing

    // Then - Verify score increased by 1
    assertEquals(1, scoreBoard.getScore());
    
    // When - Bird passes another pipe
    scoreBoard.updateScore(); // Update score again
    
    // Then - Verify score increased by 2
    assertEquals(2, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * Used to satisfy JUnit requirements without importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}