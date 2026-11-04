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
   * Test that the main class can be instantiated and the game can be started.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitialization() {
    // Test that we can create a Game instance without exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial state
    assertEquals(0, game.getScoreBoard().getScore());
    assertTrue(game.getPipes().isEmpty());
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird at a position that should not collide initially
    Bird bird = new Bird();
    bird.setY(200.0); // Middle of the screen
    
    // Create a pipe that doesn't collide with the bird
    Pipe pipe = new Pipe(100.0); // Positioned to the right of the bird
    pipe.generate(); // Generate random heights
    
    // Add the pipe to the game's pipe list
    game.getPipes().add(pipe);
    
    // Check collision - should not collide since bird is above the pipe gap
    boolean collision = game.getCollisionDetector().detectCollision(bird, game.getPipes());
    assertFalse(collision, "Bird should not collide with pipe in this scenario");
    
    // Now test with a bird positioned to collide with the top pipe
    bird.setY(0.0); // Bird at top of screen
    collision = game.getCollisionDetector().detectCollision(bird, game.getPipes());
    assertTrue(collision, "Bird should collide with top pipe when near the top");
    
    // Reset bird and test with bottom pipe collision
    bird.setY(350.0); // Bird near bottom of screen
    collision = game.getCollisionDetector().detectCollision(bird, game.getPipes());
    assertTrue(collision, "Bird should collide with bottom pipe when near the bottom");
  }
}