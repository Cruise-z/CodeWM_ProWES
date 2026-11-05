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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be initialized and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial score is zero
    assertEquals(0, game.getScore());
    
    // Verify game is not running initially
    assertFalse(game.isRunning());
  }

  /**
   * Test the core collision detection rule with a simple case.
   * This validates one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where there is no collision
    bird = new Bird(); // Bird at default position (100, 250)
    pipe = new Pipe(); // Pipe at default position (400, ...)
    pipe.generate(500); // Generate a pipe with random heights
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird down to create a potential collision scenario
    bird.flap(); // Make bird jump up
    for (int i = 0; i < 10; i++) { // Move bird down multiple times
      bird.move();
    }
    
    // Verify collision is still false (bird is above pipe)
    assertFalse(collisionDetector.detectCollision(bird, pipe));
  }
}