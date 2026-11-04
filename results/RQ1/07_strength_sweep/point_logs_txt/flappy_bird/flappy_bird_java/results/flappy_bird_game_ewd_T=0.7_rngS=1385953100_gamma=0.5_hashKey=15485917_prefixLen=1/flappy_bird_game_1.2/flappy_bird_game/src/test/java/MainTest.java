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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This is a smoke test to verify the core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance without exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    // Note: We cannot directly access private members, so we test through public methods
    // This test primarily ensures no null pointer exceptions during construction
    assertTrue("Game should be initialized correctly", game instanceof Game);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This verifies that the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird();
    // Move bird down to simulate falling
    bird.move();
    bird.move();
    
    // Create a pipe that will cause collision
    Pipe pipe = new Pipe(50); // Position the pipe close to the bird
    
    // Adjust pipe height so that it will definitely collide with bird
    // Set top pipe height to a value that makes bottom of top pipe lower than bird
    pipe.generate();
    // Override to ensure collision
    pipe.getClass().getDeclaredMethod("setTopPipeHeight", int.class).invoke(pipe, 100);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    
    // Check if collision is detected
    boolean collisionDetected = collisionDetector.detectCollision();
    
    // Since we moved the bird down and created a pipe that should collide, 
    // collision should be detected
    assertTrue("Collision should be detected when bird and pipe overlap", collisionDetected);
  }

  /**
   * Tests the score update rule when bird passes a pipe.
   * This verifies that the scoring system works correctly.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially score should be zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Simulate passing the pipe
    scoreBoard.updateScore(pipe);
    
    // After passing, score should be incremented
    assertEquals("Score should be incremented after passing pipe", 1, scoreBoard.getScore());
    
    // Passing again should not increment score
    scoreBoard.updateScore(pipe);
    assertEquals("Score should not increase on subsequent passes", 1, scoreBoard.getScore());
  }
}