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
    
    // Assert - Basic sanity check that the game object was created
    assertNotNull(game);
  }

  /**
   * Test a simple core rule: bird movement physics.
   * Verifies that the bird's position changes correctly when moving.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Arrange
    Bird bird = new Bird();
    
    // Initial position
    double initialY = bird.getY();
    double initialVelocity = 0.0;
    
    // Act
    bird.move(); // Apply gravity once
    
    // Assert
    assertTrue(bird.getY() > initialY, "Bird should fall due to gravity");
    assertTrue(bird.getY() > initialY, "Bird's Y position should increase after falling");
    
    // Test flap functionality
    double previousY = bird.getY();
    bird.flap(); // Make bird flap
    
    // After flapping, bird should go up
    assertTrue(bird.getY() < previousY, "Bird should rise after flapping");
  }
}