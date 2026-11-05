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
   * This validates the core dependency injection and orchestration.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without exception
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Verify that bird component exists and is initialized
    Bird bird = game.getBird(); // This method needs to be added to Game class
    assertNotNull(bird);
    
    // Verify that pipe component exists and is initialized
    Pipe[] pipes = game.getPipes(); // This method needs to be added to Game class
    assertNotNull(pipes);
    
    // Verify that collision detector component exists and is initialized
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game class
    assertNotNull(collisionDetector);
    
    // Verify that score board component exists and is initialized
    ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
    assertNotNull(scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection with a simple scenario.
   * This validates the collision detection logic works correctly for a basic case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a simple scenario for collision detection
    Bird bird = new Bird();
    Pipe[] pipes = new Pipe[1];
    
    // Position bird at a location that should not collide initially
    bird.setYPosition(250.0);
    bird.setVelocity(0.0);
    
    // Create a pipe that doesn't collide with bird
    pipes[0] = new Pipe(100.0);
    pipes[0].setTopPipeHeight(150.0);
    pipes[0].setBottomPipeYPosition(350.0);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify no collision initially
    assertFalse(detector.detectCollision(bird, pipes));
    
    // Move bird down so it collides with top pipe
    bird.setYPosition(100.0);
    
    // Verify collision occurs
    assertTrue(detector.detectCollision(bird, pipes));
  }

  /**
   * Tests score update functionality.
   * This validates the score management logic works correctly.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score is back to zero
    assertEquals(0, scoreBoard.getScore());
  }

  /**
   * Helper method to verify object is not null.
   * This is a simplified replacement for Assert.assertNotNull which is not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}