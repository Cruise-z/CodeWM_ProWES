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

package com.example.flappybird;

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
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertTrue("Game should be running initially", game.isRunning());
    assertEquals("Initial score should be 0", 0, game.getScore());
    
    // Verify that game components are properly initialized
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    
    assertNotNull("Bird should not be null", bird);
    assertNotNull("Pipe should not be null", pipe);
    
    // Verify bird properties
    assertEquals("Bird default x position should be 100", 100, bird.getXPosition());
    assertEquals("Bird default y position should be 250", 250, bird.getYPosition());
    assertEquals("Bird default velocity should be 0", 0, bird.getVelocity());
    
    // Verify pipe properties
    assertEquals("Pipe default x position should be 800", 800, pipe.getXPosition());
    assertEquals("Pipe default width should be 50", 50, pipe.getWidth());
    assertEquals("Pipe default gap should be 150", 150, pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() - pipe.getTopPipeHeight());
  }

  /**
   * Test the basic collision detection rule.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a game instance
    Game game = new Game();
    
    // Get components
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    CollisionDetector collisionDetector = game.collisionDetector; // Accessing private field for test
    
    // Test case 1: No collision (bird above pipe)
    bird = new Bird(100, 100); // Bird positioned above pipe
    pipe = new Pipe(50, 150, 3, 300);
    pipe = new Pipe(50, 150, 3, 300);
    pipe.setXPosition(200); // Position pipe to the right of bird
    pipe.setTopPipeHeight(100);
    pipe.setBottomPipeY(250);
    
    assertFalse("No collision should occur when bird is above pipe",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision with top pipe
    bird = new Bird(200, 50); // Bird positioned to collide with top pipe
    pipe = new Pipe(50, 150, 3, 300);
    pipe.setXPosition(200);
    pipe.setTopPipeHeight(100);
    pipe.setBottomPipeY(250);
    
    assertTrue("Collision should occur when bird hits top pipe",
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision with bottom pipe
    bird = new Bird(200, 200); // Bird positioned to collide with bottom pipe
    pipe = new Pipe(50, 150, 3, 300);
    pipe.setXPosition(200);
    pipe.setTopPipeHeight(100);
    pipe.setBottomPipeY(250);
    
    assertTrue("Collision should occur when bird hits bottom pipe",
        collisionDetector.detectCollision(bird, pipe));
  }
  
  /**
   * Helper method to check if object is not null.
   */
  private void assertNotNull(String message, Object obj) {
    if (obj == null) {
      throw new AssertionError(message);
    }
  }
}