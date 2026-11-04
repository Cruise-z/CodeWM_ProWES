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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game);
    
    // Verify initial game state
    assertFalse(game.isRunning());
  }

  /**
   * Test the core rule of bird movement.
   * This verifies that the bird moves correctly with gravity applied.
   */
  @Test
  public void testBirdMovement() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's position changed due to gravity
    assertTrue(bird.getYPosition() > initialY);
    
    // Verify that the bird's velocity increased due to gravity
    assertTrue(bird.getVelocity() > initialVelocity);
  }

  /**
   * Test the core rule of pipe generation.
   * This verifies that pipes are generated with appropriate heights.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Verify that pipe positions are set correctly
    assertTrue(pipe.getTopPipeY() < pipe.getBottomPipeY());
    assertTrue(pipe.getTopPipeY() < 600); // Top pipe should be within screen bounds
    assertTrue(pipe.getBottomPipeY() > 0); // Bottom pipe should be within screen bounds
  }

  /**
   * Test the core rule of collision detection.
   * This verifies that collision detection works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird and pipe for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Initially, there should be no collision
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the core rule of score updates.
   * This verifies that scores are updated correctly when pipes are passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board and pipe
    ScoreBoard scoreBoard = new ScoreBoard();
    Pipe pipe = new Pipe();
    
    // Initial score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score when passing the pipe
    scoreBoard.updateScore(pipe);
    
    // Score should now be one
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids needing to import additional libraries for simple assertions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}