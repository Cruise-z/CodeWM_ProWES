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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Verify that the bird component exists
    Bird bird = game.getBird(); // Assuming we add a getter for bird in Game.java
    assertNotNull(bird);
    
    // Verify that the pipe component exists
    Pipe pipe = game.getPipe(); // Assuming we add a getter for pipe in Game.java
    assertNotNull(pipe);
    
    // Verify that the collision detector component exists
    CollisionDetector collisionDetector = game.getCollisionDetector(); // Assuming we add a getter for collisionDetector in Game.java
    assertNotNull(collisionDetector);
    
    // Verify that the scoreboard component exists
    ScoreBoard scoreBoard = game.getScoreBoard(); // Assuming we add a getter for scoreBoard in Game.java
    assertNotNull(scoreBoard);
  }

  /**
   * Test a small core rule: bird movement.
   * Verifies that the bird's position changes correctly when moving.
   */
  @Test
  public void testBirdMovement() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Store initial position
    int initialY = bird.getYPosition();
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's Y position has changed due to gravity
    assertTrue("Bird should move downward due to gravity", bird.getYPosition() > initialY);
    
    // Store position after first move
    int firstMoveY = bird.getYPosition();
    
    // Move again
    bird.move();
    
    // Verify that the bird continues to move downward
    assertTrue("Bird should continue moving downward", bird.getYPosition() > firstMoveY);
    
    // Make the bird flap
    bird.flap();
    
    // Verify that the bird's velocity has changed
    assertEquals("Bird's velocity should be set to jump force after flapping", -10, bird.getVelocity());
    
    // Store position after flapping
    int afterFlapY = bird.getYPosition();
    
    // Move again after flapping
    bird.move();
    
    // Verify that the bird moves upward after flapping
    assertTrue("Bird should move upward after flapping", bird.getYPosition() < afterFlapY);
  }

  /**
   * Test a small core rule: pipe generation and movement.
   * Verifies that pipes are generated with correct dimensions and move properly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a new pipe instance
    Pipe pipe = new Pipe();
    
    // Store initial position
    int initialX = pipe.getXPosition();
    
    // Move the pipe
    pipe.move();
    
    // Verify that the pipe's X position has decreased (moved left)
    assertTrue("Pipe should move leftward", pipe.getXPosition() < initialX);
    
    // Store position after first move
    int firstMoveX = pipe.getXPosition();
    
    // Move again
    pipe.move();
    
    // Verify that the pipe continues to move leftward
    assertTrue("Pipe should continue moving leftward", pipe.getXPosition() < firstMoveX);
    
    // Verify pipe dimensions
    assertEquals("Pipe width should be 50", 50, pipe.getWidth());
    
    // Generate a new pipe
    int oldTopHeight = pipe.getTopPipeHeight();
    int oldBottomHeight = pipe.getBottomPipeHeight();
    int oldX = pipe.getXPosition();
    
    pipe.generate();
    
    // Verify that the pipe has new heights and position
    assertFalse("New pipe should have different top height", pipe.getTopPipeHeight() == oldTopHeight);
    assertFalse("New pipe should have different bottom height", pipe.getBottomPipeHeight() == oldBottomHeight);
    assertEquals("Pipe should be regenerated at default x position", 400, pipe.getXPosition());
    
    // Verify that the pipe is not marked as passed initially
    assertFalse("New pipe should not be marked as passed", pipe.isPassed(100));
    
    // Test passing logic
    assertTrue("Pipe should be marked as passed when bird passes it", pipe.isPassed(450));
    assertFalse("Pipe should not be marked as passed again", pipe.isPassed(500));
  }

  /**
   * Test a small core rule: collision detection.
   * Verifies that collisions are detected correctly between bird and pipes.
   */
  @Test
  public void testCollisionDetection() {
    // Create a new collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a bird at default position
    Bird bird = new Bird();
    
    // Create a pipe at default position
    Pipe pipe = new Pipe();
    
    // Verify no collision initially
    assertFalse("No collision should occur initially", collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position where it might collide with top pipe
    bird = new Bird(); // Reset bird to default position
    bird.move(); // Move once to get some velocity
    bird.move(); // Move again
    
    // Verify collision with top pipe
    assertTrue("Bird should collide with top pipe when it hits it", collisionDetector.detectCollision(bird, pipe));
    
    // Create a new bird at a position that won't hit the top pipe
    Bird bird2 = new Bird();
    bird2 = new Bird();
    bird2.move();
    bird2.move();
    bird2.move();
    bird2.move();
    
    // Create a new pipe with a large top pipe
    Pipe pipe2 = new Pipe();
    pipe2 = new Pipe();
    pipe2.generate(); // Generate a new pipe with random heights
    pipe2 = new Pipe();
    pipe2.generate();
    
    // Verify no collision with bottom pipe
    assertFalse("No collision should occur with bottom pipe", collisionDetector.detectCollision(bird2, pipe2));
  }

  /**
   * Test a small core rule: score management.
   * Verifies that scores are updated correctly when pipes are passed.
   */
  @Test
  public void testScoreManagement() {
    // Create a new score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals("Score should be 1 after update", 1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    
    // Verify score increased again
    assertEquals("Score should be 2 after second update", 2, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals("Score should be 0 after reset", 0, scoreBoard.getScore());
  }

  // Helper method to check if object is not null
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}