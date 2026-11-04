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
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we verify that the game components are correctly wired
    // by checking that we can create them without issues
    Bird bird = new Bird();
    Pipe pipe = new Pipe(400.0);
    CollisionDetector collisionDetector = new CollisionDetector(bird, pipe);
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify that individual components work as expected
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
    
    // Test basic bird functionality
    assertEquals(250.0, bird.getYPosition(), 0.01);
    bird.flap();
    assertTrue(bird.getYVelocity() < 0);
    
    // Test basic pipe functionality
    assertEquals(400, pipe.getXPosition(), 0.01);
    assertFalse(pipe.isPassed());
    
    // Test basic score functionality
    assertEquals(0, scoreBoard.getScore());
    scoreBoard.updateScore(pipe);
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This verifies the collision detection logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(50.0); // Position the pipe close to bird's initial position
    
    // Test collision detection with no collision (bird above pipe)
    CollisionDetector detector = new CollisionDetector(bird, pipe);
    assertFalse(detector.detectCollision());
    
    // Test collision detection with actual collision
    // Move bird down to simulate collision
    bird.setYPosition(300.0); // Position bird to collide with bottom pipe
    assertTrue(detector.detectCollision());
  }
}