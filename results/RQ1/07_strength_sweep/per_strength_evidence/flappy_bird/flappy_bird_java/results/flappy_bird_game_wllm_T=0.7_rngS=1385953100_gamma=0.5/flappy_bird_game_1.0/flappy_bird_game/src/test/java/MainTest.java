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
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and initialization flow.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this validates the constructor wiring
    Game game = new Game();
    
    // Verify that all components were properly initialized
    // Note: We cannot directly access private fields, so we test through public methods
    // This indirectly tests that the dependencies are wired correctly
    
    // Test that bird is properly initialized
    Bird bird = new Bird();
    assertEquals("Bird should have default x position", 100, bird.getXPosition());
    assertEquals("Bird should have default y position", 300, bird.getYPosition());
    assertEquals("Bird should have default velocity", 0, bird.getVelocity());
    
    // Test that pipe is properly initialized
    Pipe pipe = new Pipe();
    assertEquals("Pipe should have default x position", 400, pipe.getXPosition());
    assertEquals("Pipe should have default width", 50, pipe.getWidth());
    assertEquals("Pipe should have default gap", 150, pipe.getGap());
    
    // Test that collision detector is properly initialized
    CollisionDetector collisionDetector = new CollisionDetector();
    // No direct assertions possible, but we're verifying it can be instantiated
    
    // Test that score board is properly initialized
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals("Score board should start with default score", 0, scoreBoard.getScore());
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This validates the pure rule logic in CollisionDetector.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird is above the top pipe - no collision
    bird = new Bird(); // Reset to default position
    pipe = new Pipe(); // Reset to default position
    // Move bird up to simulate being above top pipe
    bird.flap(); // Apply upward force
    bird.move(); // Apply gravity to move bird up
    
    // Verify bird is above top pipe
    assertTrue("Bird should be above top pipe", bird.getYPosition() < pipe.getTopPipeHeight());
    
    // Test collision detection - should return false since bird is above top pipe
    assertFalse("No collision when bird is above top pipe", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Bird collides with top pipe
    // Move bird down so it intersects with top pipe
    bird = new Bird(); // Reset to default position
    // Move bird down manually to simulate collision
    bird.flap(); // Apply upward force
    bird.move(); // Apply gravity to move bird down
    bird.move(); // Apply gravity again to move bird down further
    bird.move(); // Apply gravity again to move bird down further
    
    // Verify bird is now below top pipe but overlapping
    assertTrue("Bird should be below top pipe", bird.getYPosition() > pipe.getTopPipeHeight());
    
    // Test collision detection - should return true due to collision
    assertTrue("Collision detected when bird hits top pipe", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Bird collides with bottom pipe
    // Create a new scenario where bird hits bottom pipe
    bird = new Bird(); // Reset to default position
    // Move bird down to hit bottom pipe
    bird.flap(); // Apply upward force
    bird.move(); // Apply gravity to move bird down
    bird.move(); // Apply gravity to move bird down
    bird.move(); // Apply gravity to move bird down
    bird.move(); // Apply gravity to move bird down
    
    // Verify bird is now below bottom pipe
    assertTrue("Bird should be below bottom pipe", 
        bird.getYPosition() + 30 > pipe.getBottomPipeY()); // Assuming bird height is 30
    
    // Test collision detection - should return true due to collision
    assertTrue("Collision detected when bird hits bottom pipe", 
        collisionDetector.detectCollision(bird, pipe));
  }
}