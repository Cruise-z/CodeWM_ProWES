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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game.getBird(), "Bird should be initialized");
    assertNotNull(game.getPipes(), "Pipes list should be initialized");
    assertNotNull(game.getCollisionDetector(), "CollisionDetector should be initialized");
    assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    
    // Verify initial score is zero
    assertEquals(0, game.getScore(), "Initial score should be zero");
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the collision detector
    CollisionDetector detector = game.getCollisionDetector();
    
    // Create a bird at position where it should collide with ground
    Bird bird = new Bird(100, 5, 1, -10); // Position near ground
    
    // Create a pipe with top pipe height 100 and gap size 100
    Pipe pipe = new Pipe(90, 100, 3, 300, 50);
    
    // Add pipe to list
    game.getPipes().add(pipe);
    
    // Test collision detection - bird hitting ground
    boolean collision = detector.detectCollision(bird, game.getPipes());
    assertTrue(collision, "Bird should collide with ground");
    
    // Test with bird at valid position
    Bird bird2 = new Bird(100, 300, 1, -10);
    boolean noCollision = detector.detectCollision(bird2, game.getPipes());
    assertFalse(noCollision, "Bird should not collide with anything at valid position");
  }
}