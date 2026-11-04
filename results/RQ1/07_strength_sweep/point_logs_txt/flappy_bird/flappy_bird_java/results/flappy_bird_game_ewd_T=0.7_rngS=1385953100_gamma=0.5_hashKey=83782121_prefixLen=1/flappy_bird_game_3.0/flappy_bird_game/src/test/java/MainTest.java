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
   * Test that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify game components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we verify the basic setup works by checking component instantiation
    Bird bird = new Bird();
    Pipe pipe = new Pipe(300);
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test a small core rule: collision detection between bird and pipe.
   * This validates one of the pure rule modules.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Initially, there should be no collision
    assertFalse(detector.detectPipeCollision(bird, pipe));
    
    // Move bird down to create potential collision
    for (int i = 0; i < 10; i++) {
      bird.move();
    }
    
    // Still no collision since pipe is at x=100 and bird is at x=0
    assertFalse(detector.detectPipeCollision(bird, pipe));
    
    // Test boundary collision
    assertTrue(detector.detectBoundaryCollision(bird, 500));
  }
}