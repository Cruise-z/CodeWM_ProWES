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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring of the system.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Verify that we can create a Game instance without exceptions
    Game game = new Game();
    
    // Verify that the game has initialized components correctly
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertFalse(game.getPipes().isEmpty() || game.getPipes().size() >= 0); // Just checking it's a valid list
    
    // Verify initial score is zero
    assertEquals(0, game.getScore());
    
    // Verify bird starts at correct position
    assertEquals(200.0, game.getBird().getY());
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * Verifies that the bird responds to flapping and gravity.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at initial position
    Bird bird = new Bird(200.0);
    
    // Verify initial state
    assertEquals(200.0, bird.getY());
    assertEquals(0.0, bird.getVelocity());
    
    // Simulate a flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertEquals(-8.0, bird.getVelocity());
    
    // Move the bird once to apply gravity
    bird.move();
    
    // After one move with gravity, Y should decrease
    assertTrue(bird.getY() < 200.0);
    
    // Velocity should increase due to gravity
    assertTrue(bird.getVelocity() > -8.0);
  }
}