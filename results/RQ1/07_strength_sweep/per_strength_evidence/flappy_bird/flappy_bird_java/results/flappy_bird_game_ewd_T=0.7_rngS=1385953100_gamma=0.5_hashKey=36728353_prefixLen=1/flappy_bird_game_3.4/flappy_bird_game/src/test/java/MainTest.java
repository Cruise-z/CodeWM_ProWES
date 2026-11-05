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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange - Nothing needed for this test
    Game game = null;

    // Act
    try {
      game = new Game();
      assertNotNull(game, "Game should be instantiated successfully");
    } catch (Exception e) {
      fail("Game instantiation failed with exception: " + e.getMessage());
    }

    // Assert - Basic validation that the object was created
    assertNotNull(game);
  }

  /**
   * Test the collision detection logic with a simple case.
   * This validates one small core rule.
   */
  @Test
  public void testCollisionDetectionSimple() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Move bird to a position where it should collide with top pipe
    bird = new Bird(); // Reset bird position
    bird.move(); // Apply gravity once
    bird.move(); // Apply gravity again
    
    // Adjust pipe position to create a clear collision scenario
    pipe = new Pipe(50.0);
    
    CollisionDetector detector = new CollisionDetector();

    // Act
    boolean collision = detector.detectCollision(bird, pipe);

    // Assert
    assertTrue(collision, "Collision should be detected when bird hits the pipe");
  }
}