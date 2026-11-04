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
    // Arrange - No setup needed
    Game game = null;
    
    // Act
    try {
      game = new Game();
      assertNotNull(game, "Game should be instantiated successfully");
    } catch (Exception e) {
      fail("Game instantiation should not throw exception: " + e.getMessage());
    }
    
    // Assert - Basic sanity check that objects are created
    assertNotNull(game.bird, "Bird should be initialized");
    assertNotNull(game.pipes, "Pipes list should be initialized");
    assertNotNull(game.collisionDetector, "CollisionDetector should be initialized");
    assertNotNull(game.scoreBoard, "ScoreBoard should be initialized");
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This validates one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector detector = new CollisionDetector();
    
    // Move bird to a position where it should not collide
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    // Act
    boolean collision = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    // Assert
    assertFalse(collision, "Bird should not collide with pipe at initial positions");
    
    // Arrange - Move bird to a position where it should collide with top pipe
    // We'll manually set bird position to simulate collision
    bird = new Bird(); // Reset bird
    bird.move(); // Move bird down
    bird.move(); // Move bird down further
    bird.move(); // Move bird down further
    
    // Act
    collision = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    // Assert
    assertTrue(collision, "Bird should collide with pipe after falling");
  }
}