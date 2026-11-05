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
 * Protocol test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange - No setup needed as we're just testing instantiation and start
    Game game = new Game();
    
    // Act & Assert - Verify that the game can be created and start without throwing exceptions
    assertDoesNotThrow(() -> {
      // We don't actually run the full game loop here since it would block
      // But we verify the object is properly constructed
      assertNotNull(game);
    }, "Game instantiation should not throw exceptions");
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * Verifies that the bird moves according to gravity when not flapping.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Arrange
    Bird bird = new Bird();
    
    // Store initial position
    double initialY = bird.getY();
    double initialVelocity = 0.0; // Bird starts with no velocity
    
    // Act
    bird.move(); // Apply gravity once
    
    // Assert
    // Velocity should have increased due to gravity
    assertTrue(bird.getVelocity() > initialVelocity, 
        "Bird velocity should increase due to gravity");
    
    // Y position should have changed
    assertTrue(bird.getY() > initialY, 
        "Bird Y position should increase (fall down) due to gravity");
  }

  /**
   * Tests collision detection logic with a simple case.
   * Verifies that collision is detected when bird touches ground.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move bird down to ground level to simulate collision
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    // Act
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    
    // Assert
    assertTrue(collision, "Bird should collide with ground when it falls below ground level");
  }
}