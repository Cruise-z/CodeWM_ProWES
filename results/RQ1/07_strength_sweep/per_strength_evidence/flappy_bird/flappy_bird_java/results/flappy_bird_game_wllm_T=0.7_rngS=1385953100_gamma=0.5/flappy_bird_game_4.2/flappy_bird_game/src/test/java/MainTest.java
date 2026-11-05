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

package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird(), "Bird should be initialized");
    assertNotNull(game.getPipe(), "Pipe should be initialized");
    assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    
    // Verify that the game has default values
    assertEquals(0, game.getScore(), "Initial score should be 0");
  }

  /**
   * Tests the core rule of collision detection with a simple scenario.
   * This validates one small core rule functionality.
   */
  @Test
  public void testCollisionDetectionSimple() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a simple scenario where bird is not colliding
    bird = new Bird(); // Reset to default position
    pipe = new Pipe(); // Reset to default position
    
    // Move bird to a safe position
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    // Test that no collision occurs in the safe scenario
    assertFalse(collisionDetector.detectCollision(bird, pipe, 500), 
        "No collision should occur with bird in safe position");
    
    // Test collision with bottom pipe by moving bird down
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.flap(); // Make bird go up further
    bird.flap(); // Make bird go up further
    
    // Move bird down to collide with bottom pipe
    for (int i = 0; i < 10; i++) {
      bird.move();
    }
    
    // Test collision detection when bird is below the gap
    assertTrue(collisionDetector.detectCollision(bird, pipe, 500), 
        "Collision should occur when bird is below the gap");
  }
}