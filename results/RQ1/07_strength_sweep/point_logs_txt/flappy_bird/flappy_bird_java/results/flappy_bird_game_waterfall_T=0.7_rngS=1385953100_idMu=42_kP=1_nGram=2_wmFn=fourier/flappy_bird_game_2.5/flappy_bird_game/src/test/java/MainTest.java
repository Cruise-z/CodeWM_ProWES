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
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the dependency injection and component initialization.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this validates the constructor wiring
    Game game = new Game();
    
    // Verify that all components were initialized properly
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipes);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Verify default pipe count
    assertEquals(3, game.pipes.length);
    
    // Verify bird default position
    assertEquals(100, game.bird.getXPosition());
    assertEquals(250, game.bird.getYPosition());
    
    // Verify default score
    assertEquals(0, game.scoreBoard.getScore());
  }

  /**
   * Tests one small core rule: collision detection with a simple scenario.
   * This ensures the collision detection logic works correctly with a known input.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a game instance to access collision detector
    Game game = new Game();
    CollisionDetector detector = game.collisionDetector;
    
    // Create a bird at a position where it should collide
    Bird bird = new Bird();
    bird.flap(); // Make sure it has some velocity
    
    // Move bird to a position near the top of the screen
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    bird.move(); // Apply gravity again
    
    // Create a pipe that will cause collision with bird at its current position
    Pipe[] pipes = new Pipe[1];
    pipes[0] = new Pipe();
    pipes[0].generate(); // Generate random pipe heights
    
    // Manually position the pipe to overlap with bird's Y coordinate
    pipes[0].xPosition = 100; // Same X position as bird
    
    // Validate collision detection returns true for overlapping pipes
    assertTrue(detector.detectCollision(bird, pipes));
  }

  /**
   * Tests that the bird's movement logic is working correctly.
   * This validates the basic physics behavior of the bird.
   */
  @Test
  public void testBirdMovementLogic() {
    Bird bird = new Bird();
    
    // Initial position
    assertEquals(100, bird.getXPosition());
    assertEquals(250, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Move the bird once
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertTrue(bird.getYPosition() > 250); // Should be below starting position
    assertEquals(1, bird.getVelocity()); // Gravity applied
    
    // Make the bird flap
    bird.flap();
    assertEquals(-10, bird.getVelocity());
    
    // Move again after flap
    bird.move();
    assertEquals(100, bird.getXPosition());
    assertTrue(bird.getYPosition() < 250); // Should be above previous position
  }

  /**
   * Tests pipe generation logic to ensure it creates valid pipe sizes.
   */
  @Test
  public void testPipeGeneration() {
    Pipe pipe = new Pipe();
    pipe.generate();
    
    // Validate generated pipe properties
    assertTrue(pipe.getTopPipeHeight() >= 50);
    assertTrue(pipe.getTopPipeHeight() <= 350);
    assertTrue(pipe.getBottomPipeHeight() >= 50);
    assertTrue(pipe.getBottomPipeHeight() <= 350);
    assertTrue(pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() + Pipe.PIPE_GAP <= 500);
    assertFalse(pipe.isPassed());
  }

  /**
   * Tests score updating logic with a passing scenario.
   */
  @Test
  public void testScoreUpdate() {
    Game game = new Game();
    ScoreBoard scoreBoard = game.scoreBoard;
    
    // Start with zero score
    assertEquals(0, scoreBoard.getScore());
    
    // Create a bird that has passed a pipe
    Bird bird = new Bird();
    bird.xPosition = 150; // Position after the pipe
    
    // Create a pipe that should be marked as passed
    Pipe[] pipes = new Pipe[1];
    pipes[0] = new Pipe();
    pipes[0].xPosition = 100; // Pipe position
    pipes[0].generate(); // Generate random heights
    
    // Update score
    scoreBoard.updateScore(pipes, bird);
    
    // Validate score increased by 1
    assertEquals(1, scoreBoard.getScore());
    
    // Validate pipe is marked as passed
    assertTrue(pipes[0].isPassed());
  }
}