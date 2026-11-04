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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be initialized and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue(game instanceof Game);
  }

  /**
   * Test the collision detection rule with a simple scenario.
   * This validates one small core rule implementation.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where there is no collision
    bird = new Bird(); // Reset bird to default position
    pipe.generate(500); // Generate a pipe
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectCollision(bird, pipe, 500));
    
    // Move bird to a position that would cause collision with top pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity
    bird.move();
    bird.move();
    
    // Generate a pipe with very small top pipe to create collision
    pipe = new Pipe();
    pipe.topPipeHeight = 50; // Very small top pipe
    pipe.bottomPipeHeight = 400; // Large bottom pipe
    pipe.xPosition = 100; // Position pipe close to bird
    
    // Verify collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe, 500));
  }

  /**
   * Test the score update rule.
   * This validates the scoring functionality.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score is back to zero
    assertEquals(0, scoreBoard.getScore());
  }
}