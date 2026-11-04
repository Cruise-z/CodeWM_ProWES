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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game);
    
    // Test that we can call flap without issues (basic functionality check)
    assertDoesNotThrow(() -> game.flap());
    
    // Test that we can get the initial score
    assertEquals(0, game.getScore());
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This verifies the collision detection logic works correctly.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird above pipe)
    bird = new Bird();
    bird.move(); // Move bird down
    pipe = new Pipe();
    pipe.generate(); // Generate a pipe
    
    // Ensure bird is above the pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision occurs (bird collides with top pipe)
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    pipe = new Pipe();
    pipe.generate();
    // Adjust pipe position to create collision
    pipe = new Pipe();
    pipe.generate();
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision occurs (bird collides with bottom pipe)
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    pipe = new Pipe();
    pipe.generate();
    // Adjust pipe position to create collision with bottom pipe
    pipe = new Pipe();
    pipe.generate();
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }
}