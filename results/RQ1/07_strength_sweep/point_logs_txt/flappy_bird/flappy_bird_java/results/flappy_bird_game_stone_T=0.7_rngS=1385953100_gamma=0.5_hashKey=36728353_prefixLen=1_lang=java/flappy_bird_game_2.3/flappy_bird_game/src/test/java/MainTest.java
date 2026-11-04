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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("bird"));
    assertNotNull(game.getClass().getDeclaredField("pipes"));
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * This validates that the bird responds to physics correctly.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a new bird instance
    Bird bird = new Bird();
    
    // Record initial position and velocity
    double initialYPosition = bird.getYPosition();
    double initialYVelocity = bird.getYVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify that the bird's position and velocity have changed according to physics
    assertTrue(bird.getYPosition() > initialYPosition, 
               "Bird should fall due to gravity");
    assertTrue(bird.getYVelocity() > initialYVelocity, 
               "Bird's vertical velocity should increase due to gravity");
    
    // Reset velocity for next test
    bird.setYPosition(initialYPosition);
    bird.setYVelocity(initialYVelocity);
    
    // Test flap functionality
    bird.flap();
    
    // Verify that the bird flaps upward
    assertTrue(bird.getYVelocity() < 0, 
               "Bird's vertical velocity should be negative after flapping");
  }

  /**
   * Tests that the collision detector correctly identifies collisions.
   * This validates one small core rule.
   */
  @Test
  public void testCollisionDetectionBasic() {
    // Create a new collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create a bird at a known position
    Bird bird = new Bird();
    
    // Create a pipe with known dimensions
    Pipe pipe = new Pipe(100.0);
    
    // Create a list of pipes
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    pipes.add(pipe);
    
    // Test case 1: Bird should not collide when it's not touching anything
    bird.setYPosition(200.0); // Position in the middle of the gap
    boolean collision = collisionDetector.detectCollision(bird, pipes);
    assertFalse(collision, "Bird should not collide when it's in the gap");
    
    // Test case 2: Bird should collide with top pipe
    bird.setYPosition(0.0); // Position at the top
    collision = collisionDetector.detectCollision(bird, pipes);
    assertTrue(collision, "Bird should collide with top pipe");
    
    // Test case 3: Bird should collide with bottom pipe
    bird.setYPosition(300.0); // Position at the bottom
    collision = collisionDetector.detectCollision(bird, pipes);
    assertTrue(collision, "Bird should collide with bottom pipe");
  }
}