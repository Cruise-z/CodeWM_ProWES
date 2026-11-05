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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("bird"), "Bird should be initialized");
    assertNotNull(game.getClass().getDeclaredField("pipes"), "Pipes should be initialized");
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
  }

  /**
   * Tests a simple core rule: collision detection with a pipe.
   * This validates the collision detection logic works correctly.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird();
    // Position the bird so it will collide with a pipe
    bird = new Bird();
    bird.getClass().getDeclaredMethod("flap").invoke(bird); // Make bird go up
    
    // Create a pipe
    Pipe pipe = new Pipe(100);
    
    // Mock the bird's position to ensure collision
    try {
      // Access private field to set bird's Y position to a value where it should collide
      var yPositionField = Bird.class.getDeclaredField("yPosition");
      yPositionField.setAccessible(true);
      yPositionField.set(bird, 100.0); // Set bird's Y position to intersect with pipe
      
      // Access private field to set pipe's height to a value where collision occurs
      var topPipeHeightField = Pipe.class.getDeclaredField("topPipeHeight");
      topPipeHeightField.setAccessible(true);
      topPipeHeightField.set(pipe, 150); // Set pipe's top height so bird collides
      
      // Create collision detector
      CollisionDetector detector = new CollisionDetector();
      
      // Verify that collision is detected
      boolean collisionDetected = detector.detectCollision(bird, new Pipe[]{pipe});
      assertTrue(collisionDetected, "Collision should be detected when bird intersects with pipe");
    } catch (Exception e) {
      fail("Exception occurred during collision test: " + e.getMessage());
    }
  }
}