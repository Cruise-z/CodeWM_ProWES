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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and initialization flow.
   */
  @Test
  public void testGameInitialization() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial game state
    assertFalse(game.isRunning());
    assertEquals(0, game.getScore());
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This validates the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Game game = new Game();
    Bird bird = game.getBird();
    Pipe pipe = game.getPipe();
    CollisionDetector collisionDetector = game.getCollisionDetector();
    
    // Test case 1: Bird should not collide with pipe at default positions
    assertFalse(collisionDetector.detectCollision(bird, pipe, game.getWindowHeight()));
    
    // Test case 2: Manually set positions to create a collision scenario
    // Move bird to position where it would hit the top pipe
    bird = new Bird();
    bird.move(); // Apply gravity to move bird down
    
    // Create a pipe with very short top pipe to cause collision
    pipe = new Pipe();
    pipe.generate(game.getWindowHeight());
    
    // Adjust pipe to be close to bird
    pipe = new Pipe();
    pipe.topPipeHeight = 100;
    pipe.bottomPipeHeight = game.getWindowHeight() - 100 - 150; // DEFAULT_GAP_SIZE = 150
    pipe.xPosition = 130; // Close to bird's default x position
    
    // Verify collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe, game.getWindowHeight()));
    
    // Test case 3: Bird hitting the ground
    Bird groundHitBird = new Bird();
    groundHitBird.yPosition = 0;
    groundHitBird.velocity = 0;
    
    assertTrue(collisionDetector.detectCollision(groundHitBird, pipe, game.getWindowHeight()));
  }

  /**
   * Helper method to assert non-null values.
   * This avoids needing to import additional assertion libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Expected object to be non-null");
    }
  }
}