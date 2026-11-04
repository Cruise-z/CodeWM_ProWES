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
    
    // Verify that the game initializes correctly
    assertNotNull(game);
    
    // Verify that the game is initially not running
    assertFalse(game.isRunning());
    
    // Test that we can call flap without issues (this is a basic integration test)
    assertDoesNotThrow(() -> game.flap());
  }

  /**
   * Tests the core rule of collision detection with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create components needed for collision detection
    Bird bird = new Bird(100, 300, 1, -10);
    Pipe pipe = new Pipe(200, 150, 3, 300, 50);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test a case where there's no collision
    boolean collision = collisionDetector.detectCollision(
        bird.getXPosition(), 
        bird.getYPosition(),
        pipe.getXPosition(),
        pipe.getTopPipeHeight(),
        pipe.getBottomPipeHeight(),
        pipe.getTopPipeY(),
        pipe.getBottomPipeY()
    );
    
    // With default positions, there should be no collision
    assertFalse(collision, "No collision expected with default positions");
    
    // Test with overlapping positions to trigger collision
    // Move bird closer to pipe horizontally
    Bird bird2 = new Bird(220, 300, 1, -10);
    
    // Move pipe to match bird's position
    Pipe pipe2 = new Pipe(200, 150, 3, 300, 50);
    
    boolean collision2 = collisionDetector.detectCollision(
        bird2.getXPosition(), 
        bird2.getYPosition(),
        pipe2.getXPosition(),
        pipe2.getTopPipeHeight(),
        pipe2.getBottomPipeHeight(),
        pipe2.getTopPipeY(),
        pipe2.getBottomPipeY()
    );
    
    // With adjusted positions, there should be a collision
    assertTrue(collision2, "Collision expected with adjusted positions");
  }
}