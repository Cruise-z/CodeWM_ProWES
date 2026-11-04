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
   * Test basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates that all core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this tests the basic wiring
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
    
    // Test that we can access the bird's properties
    Bird bird = game.getBird();
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition());
    assertEquals(0, bird.getVelocity());
    
    // Test that we can access the pipe's properties
    Pipe pipe = game.getPipe();
    assertEquals(800, pipe.getXPosition());
    assertEquals(300, pipe.getTopPipeHeight());
    assertEquals(300, pipe.getBottomPipeHeight());
    assertEquals(150, pipe.getGap());
    assertEquals(3, pipe.getSpeed());
  }

  /**
   * Test one small core rule: collision detection.
   * This validates that the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the collision detector
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Create a bird at a position where it should not collide
    Bird bird = new Bird();
    bird.move(); // Move bird to update its position
    
    // Create a pipe that should not cause collision
    Pipe pipe = new Pipe(200, 200, 200, 150, 3);
    
    // Test no collision case
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Create a bird that should collide with the top pipe
    Bird birdCollideTop = new Bird();
    birdCollideTop.flap(); // Make bird go up
    birdCollideTop.move(); // Move bird up
    
    // Create a pipe that causes collision with top pipe
    Pipe pipeTopCollision = new Pipe(100, 50, 500, 150, 3);
    
    // Test collision with top pipe
    assertTrue(collisionDetector.detectCollision(birdCollideTop, pipeTopCollision));
    
    // Create a bird that should collide with the bottom pipe
    Bird birdCollideBottom = new Bird();
    birdCollideBottom.move(); // Move bird down
    birdCollideBottom.move();
    birdCollideBottom.move();
    
    // Create a pipe that causes collision with bottom pipe
    Pipe pipeBottomCollision = new Pipe(100, 300, 200, 150, 3);
    
    // Test collision with bottom pipe
    assertTrue(collisionDetector.detectCollision(birdCollideBottom, pipeBottomCollision));
  }

  /**
   * Test score update functionality.
   * This validates that the scoring system works correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the score board
    ScoreBoard scoreBoard = game.getScoreBoard();
    
    // Initial score should be zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Score should now be one
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    
    // Score should now be two
    assertEquals(2, scoreBoard.getScore());
  }

  /**
   * Helper method to check if an object is not null.
   * This avoids importing Assert.notNull from any framework.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}