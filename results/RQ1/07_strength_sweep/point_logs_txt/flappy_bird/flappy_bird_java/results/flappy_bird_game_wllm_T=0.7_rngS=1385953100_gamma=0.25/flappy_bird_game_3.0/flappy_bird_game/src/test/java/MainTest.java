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
   * Test basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and initialization flow.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Verify that the game is not running initially
    assertFalse(game.isRunning());
    
    // Test that we can call flap without issues (basic functionality)
    assertDoesNotThrow(() -> game.flap());
    
    // Test that we can get the initial score (should be 0)
    assertEquals(0, game.getScore());
  }

  /**
   * Test one small core rule: collision detection with ground.
   * This validates the collision detection logic for a basic scenario.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    Game game = new Game();
    
    // Set bird position to simulate collision with ground
    bird.setYPosition(390); // Just above ground level (380)
    
    // Verify collision is detected
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test with bird above ground level - no collision expected
    bird.setYPosition(300); // Well above ground level
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }
}