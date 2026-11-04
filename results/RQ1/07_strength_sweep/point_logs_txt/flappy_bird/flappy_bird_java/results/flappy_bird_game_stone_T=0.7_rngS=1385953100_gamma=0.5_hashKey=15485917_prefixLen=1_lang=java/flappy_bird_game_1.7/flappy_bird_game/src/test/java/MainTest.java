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
    Pipe pipe = new Pipe(100); // Position the pipe at x=100
    
    // Move bird to a position that should collide with the pipe
    bird.flap(); // Give the bird upward velocity
    bird.move(); // Apply physics to move bird
    
    // Create a collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Test collision detection
    boolean collision = detector.detectCollision(bird, List.of(pipe));
    assertFalse("Bird should not collide initially", collision);
    
    // Move bird down to simulate collision
    bird = new Bird(); // Reset bird position
    bird.move(); // Apply gravity
    bird.move();
    bird.move();
    
    collision = detector.detectCollision(bird, List.of(pipe));
    assertTrue("Bird should collide with pipe after falling", collision);
  }
  
  /**
   * Helper method to check if object is not null.
   * This is a simplified version of Assert.assertNotNull for demonstration purposes.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}