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

import java.util.List;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This is a smoke test to verify the core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance without exceptions
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    Bird bird = game.getBird(); // This method needs to be added to Game class
    assertNotNull(bird);
    
    List<Pipe> pipes = game.getPipes(); // This method needs to be added to Game class
    assertNotNull(pipes);
    
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game class
    assertNotNull(collisionDetector);
    
    ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
    assertNotNull(scoreBoard);
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This validates a fundamental game mechanic.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a simple scenario where collision should occur
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0); // Position the pipe at x=100
    
    // Move bird to a position where it should collide with the pipe
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity
    bird.move();
    
    // Create a list of pipes for the collision detector
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify that collision is detected when bird hits pipe
    boolean collisionDetected = detector.detectCollision(bird, pipes);
    assertTrue("Collision should be detected when bird hits pipe", collisionDetected);
  }

  /**
   * Tests score update rule when bird passes through a pipe.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0); // Position the pipe at x=100
    
    // Move bird past the pipe
    bird.flap(); // Make bird go up
    bird.move(); // Apply gravity
    bird.move();
    
    // Simulate bird passing the pipe
    bird.move();
    bird.move();
    
    // Create a list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Update score
    int initialScore = scoreBoard.getScore();
    int updatedScore = scoreBoard.updateScore(pipes, bird);
    
    // Verify that score was incremented
    assertEquals("Score should be incremented when bird passes pipe", 
                 initialScore + 1, updatedScore);
  }
  
  /**
   * Helper method to check if object is not null.
   * This mimics the functionality of Assert.assertNotNull.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}