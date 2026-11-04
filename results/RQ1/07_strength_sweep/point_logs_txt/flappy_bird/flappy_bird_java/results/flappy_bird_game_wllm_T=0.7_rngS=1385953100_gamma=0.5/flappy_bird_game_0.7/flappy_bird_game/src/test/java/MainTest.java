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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the core rule of bird flapping.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBirdFlap() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial velocity of the bird
    int initialVelocity = game.bird.getVelocity();
    
    // Make the bird flap
    game.flap();
    
    // Verify that the bird's velocity has changed
    int newVelocity = game.bird.getVelocity();
    assertEquals("Bird velocity should change after flapping", 
                 Bird.JUMP_FORCE, newVelocity);
  }

  /**
   * Test the core rule of pipe generation.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testPipeGeneration() {
    // Create a new game instance
    Game game = new Game();
    
    // Store the initial pipe position
    int initialXPosition = game.pipe.getXPosition();
    
    // Generate a new pipe
    game.pipe.generate();
    
    // Verify that the pipe has been regenerated at the correct position
    int newXPosition = game.pipe.getXPosition();
    assertEquals("Pipe should be regenerated at default x position",
                 Pipe.DEFAULT_X_POSITION, newXPosition);
    
    // Verify that the pipe has not been marked as passed
    assertFalse("Pipe should not be marked as passed after generation",
                game.pipe.isPassed());
  }

  /**
   * Test the core rule of collision detection.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testCollisionDetection() {
    // Create a new game instance
    Game game = new Game();
    
    // Create a bird at a position that should not collide with the pipe
    Bird bird = new Bird();
    bird = game.bird; // Use the bird from the game
    
    // Create a pipe with a gap that allows the bird to pass through
    Pipe pipe = new Pipe();
    pipe = game.pipe; // Use the pipe from the game
    
    // Verify that no collision occurs initially
    boolean collision = game.collisionDetector.detectCollision(bird, pipe);
    assertFalse("No collision should occur initially", collision);
  }

  /**
   * Test the core rule of score update.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the initial score
    int initialScore = game.getScore();
    
    // Update the score
    game.scoreBoard.updateScore();
    
    // Verify that the score has been updated
    int newScore = game.getScore();
    assertEquals("Score should increment by 1", initialScore + 1, newScore);
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing Assert.notNull which might not be available in all JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}