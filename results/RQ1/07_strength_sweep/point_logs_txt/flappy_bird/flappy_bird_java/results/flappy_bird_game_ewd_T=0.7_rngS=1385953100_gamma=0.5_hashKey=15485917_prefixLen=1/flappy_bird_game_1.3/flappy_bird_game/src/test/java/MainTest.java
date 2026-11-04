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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that the Game class can be instantiated without throwing exceptions
    Game game = new Game();
    
    // Verify that the Bird class can be instantiated without throwing exceptions
    Bird bird = new Bird();
    
    // Verify that the Pipe class can be instantiated without throwing exceptions
    Pipe pipe = new Pipe(100.0);
    
    // Verify that the CollisionDetector class can be instantiated without throwing exceptions
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify that the ScoreBoard class can be instantiated without throwing exceptions
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify that all classes have the expected methods and properties
    assertEquals(250.0, bird.getYPosition(), 0.01);
    assertEquals(0.0, bird.getYVelocity(), 0.01);
    assertEquals(30, bird.getWidth());
    assertEquals(30, bird.getHeight());
    
    assertEquals(100.0, pipe.getXPosition(), 0.01);
    assertTrue(pipe.getTopPipeHeight() >= 50);
    assertTrue(pipe.getTopPipeHeight() <= 300);
    assertEquals(50, Pipe.getPipeWidth());
    assertTrue(pipe.getTopPipeBottomY() > 0);
    assertTrue(pipe.getBottomPipeTopY() > pipe.getTopPipeBottomY());
    
    // Verify that the game can be started without throwing exceptions
    // Note: This test doesn't actually run the full game loop, just verifies setup
    game.startGame();
    
    // Verify that the score board works correctly
    assertEquals(0, scoreBoard.getScore());
    scoreBoard.updateScore(true);
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Tests a small core rule: collision detection with a pipe.
   */
  @Test
  public void testCollisionDetectionWithPipe() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird();
    bird.move(); // Move the bird down to create a position that might collide
    
    // Create a pipe at a position that would cause collision with the bird
    Pipe pipe = new Pipe(100.0); // Position the pipe at x=100
    pipe.generate(); // Generate a random pipe height
    
    // Modify the pipe's vertical positions to ensure collision
    // Make the top pipe end at y=50 and bottom pipe start at y=200
    // This means bird at y=250 should collide with bottom pipe
    pipe = new Pipe(100.0);
    pipe.topPipeHeight = 50;
    pipe.topPipeBottomY = 50;
    pipe.bottomPipeTopY = 200;
    
    // Create a collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create array of pipes for the collision detector
    Pipe[] pipes = {pipe};
    
    // Verify that collision is detected when bird is below the top pipe
    // and above the bottom pipe
    boolean collision = collisionDetector.detectCollision(bird, pipes);
    
    // Since bird starts at y=250, and pipe top ends at y=50, 
    // and pipe bottom starts at y=200, the bird should be inside the gap
    // So no collision should occur
    assertFalse("No collision expected when bird is within pipe gap", collision);
    
    // Now test case where bird hits bottom of pipe
    bird = new Bird();
    bird.yPosition = 220; // Position bird right before bottom of pipe
    
    collision = collisionDetector.detectCollision(bird, pipes);
    assertTrue("Collision expected when bird hits bottom of pipe", collision);
  }
}