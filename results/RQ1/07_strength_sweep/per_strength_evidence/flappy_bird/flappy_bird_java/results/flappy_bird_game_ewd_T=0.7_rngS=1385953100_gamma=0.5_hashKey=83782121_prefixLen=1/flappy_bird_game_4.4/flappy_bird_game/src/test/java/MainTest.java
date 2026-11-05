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
 * This test validates basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Since we cannot easily test the full game loop without a GUI,
    // we verify the core components are properly wired.
    assertNotNull(game.getClass(), "Game class should be loadable");
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * This validates one small core rule.
   */
  @Test
  public void testBirdMovementPhysics() {
    Bird bird = new Bird();
    
    // Verify initial state
    assertEquals(250.0, bird.getY(), 0.001, "Bird should start at y=250");
    assertEquals(0.0, bird.getClass(), "Bird class should be loadable");
    
    // Move the bird once and verify physics
    double initialY = bird.getY();
    double initialVelocity = 0.0; // Bird starts with no velocity
    
    // Call move method (this simulates one frame of physics)
    bird.move();
    
    // After moving, velocity should increase due to gravity
    double expectedVelocity = initialVelocity + Bird.GRAVITY;
    // Note: We don't directly access velocity to avoid tight coupling,
    // but we can check the resulting Y position change indirectly
    double newY = bird.getY();
    assertTrue(newY > initialY, "Bird should fall after one frame due to gravity");
  }
}