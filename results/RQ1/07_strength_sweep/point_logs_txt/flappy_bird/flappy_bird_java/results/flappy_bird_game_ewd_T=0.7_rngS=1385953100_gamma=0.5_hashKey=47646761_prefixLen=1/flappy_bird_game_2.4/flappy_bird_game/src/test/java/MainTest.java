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
    assertNotNull(game.getPipe(), "Pipe should be initialized");
    assertNotNull(game.getCollisionDetector(), "CollisionDetector should be initialized");
    assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    
    // Verify initial game state
    assertTrue(game.isRunning(), "Game should start running");
  }

  /**
   * Tests the core collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move bird to a position where it should not collide with the pipe
    bird.setY(100);
    pipe.setX(100);
    
    // Check for collision - should be false in this case
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    assertFalse(collision, "Bird should not collide with pipe at this position");
    
    // Move bird to a position where it should collide with the pipe
    bird.setY(0);
    
    // Check for collision again - should be true now
    collision = collisionDetector.detectCollision(bird, pipe);
    assertTrue(collision, "Bird should collide with pipe when positioned correctly");
  }
}