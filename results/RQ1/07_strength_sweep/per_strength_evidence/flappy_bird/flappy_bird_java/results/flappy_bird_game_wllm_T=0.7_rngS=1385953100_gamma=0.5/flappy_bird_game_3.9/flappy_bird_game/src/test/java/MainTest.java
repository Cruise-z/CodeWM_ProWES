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

package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Verify initial state
    assertEquals(0, game.getScore());
    assertFalse(game.isGameOver());
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * This validates one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector detector = new CollisionDetector();
    
    // Set up a scenario where there is no collision
    bird = new Bird();
    bird.move(); // Move bird to default position
    
    pipe = new Pipe();
    pipe.generate(600); // Generate pipe with default gap
    
    // Verify no collision initially
    assertFalse(detector.detectCollision(bird, pipe));
    
    // Move bird to position that should cause collision
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up several times
    bird.move();
    bird.move();
    bird.move();
    bird.move();
    
    // Generate a pipe that might collide with bird
    pipe = new Pipe();
    pipe.generate(600);
    pipe.move(); // Move pipe to bird's x position
    
    // Verify collision occurs
    assertTrue(detector.detectCollision(bird, pipe));
  }
}