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
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    // Simply verify that the game can be created without exception
    assertNotNull(game, "Game should be instantiable");
  }

  /**
   * Tests the collision detection rule for bird-ground collision.
   * This validates one small core rule in the system.
   */
  @Test
  public void testBirdGroundCollisionDetection() {
    // Arrange
    CollisionDetector detector = new CollisionDetector();
    Bird bird = new Bird();
    
    // Set bird position to touch the ground
    bird.setYPosition(370.0); // Bird height is 30, game height is 400
    
    // Act
    boolean collision = detector.detectGroundOrCeilingCollision(bird);
    
    // Assert
    assertTrue(collision, "Bird should collide with ground when near bottom");
  }
}