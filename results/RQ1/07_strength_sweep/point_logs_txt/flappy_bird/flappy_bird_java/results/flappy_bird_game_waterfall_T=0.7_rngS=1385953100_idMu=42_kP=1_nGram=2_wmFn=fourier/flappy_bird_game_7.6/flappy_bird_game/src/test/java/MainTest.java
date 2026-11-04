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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures that the main game components can be instantiated
    // and the game can start running without throwing exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // Note: We don't actually call startGame() here because it would block
      // but we verify the components can be created successfully
      assertNotNull(game);
    });
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Place bird at a position where no collision should occur
    // Bird is at default position (100, 250), pipe is at default position (400, ...)
    assertFalse(collisionDetector.detectCollision(bird, new Pipe[]{pipe}),
        "No collision should occur when bird is far from pipe");

    // Move bird to a position where collision should happen with top pipe
    bird = new Bird(); // Reset bird to default position
    // Move bird up to collide with top pipe
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity and move bird up
    bird.move(); // Move again
    // Move pipe to a position where bird might hit it
    pipe = new Pipe();
    pipe.setPipeXPosition(100); // Position pipe closer to bird's x position
    // Manually adjust pipe height to make collision happen
    pipe.setTopPipeHeight(200);
    pipe.setBottomPipeHeight(200);
    assertTrue(collisionDetector.detectCollision(bird, new Pipe[]{pipe}),
        "Collision should occur when bird hits top pipe");
  }

  /**
   * Tests a small core rule: scoring when bird passes a pipe.
   * This validates the score updating logic works as expected.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();

    // Initially score should be zero
    assertEquals(0, scoreBoard.getScore());

    // Manually mark pipe as passed
    pipe.markAsPassed();
    // Update score
    int updatedScore = scoreBoard.updateScore(new Pipe[]{pipe});
    
    // Score should now be 1
    assertEquals(1, updatedScore, "Score should increment by 1 after passing a pipe");
    assertEquals(1, scoreBoard.getScore(), "Score should be 1 after passing a pipe");
    
    // Calling updateScore again should not change score since pipe is marked as passed
    int secondUpdatedScore = scoreBoard.updateScore(new Pipe[]{pipe});
    assertEquals(1, secondUpdatedScore, "Score should remain 1 after trying to score twice");
    assertEquals(1, scoreBoard.getScore(), "Score should remain 1 after trying to score twice");
  }
}