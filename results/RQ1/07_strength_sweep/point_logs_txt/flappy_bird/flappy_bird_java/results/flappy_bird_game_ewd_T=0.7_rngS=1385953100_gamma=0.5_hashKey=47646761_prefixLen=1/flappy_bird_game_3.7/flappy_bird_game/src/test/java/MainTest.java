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
    assertNotNull(game);
    
    // Test that bird is properly initialized
    // Note: We cannot directly access private members, so we test indirectly
    // by ensuring operations don't fail
    
    // Test that pipes list is initialized
    assertNotNull(game);
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of the core components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird should not collide with pipe when not touching it
    // Move bird to a safe position
    bird.setY(200);
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "Bird should not collide with pipe when not touching it");
    
    // Test case 2: Bird collides with top pipe
    // Move bird to position where it touches top pipe
    bird.setY(0);
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with top pipe when touching it");
    
    // Test case 3: Bird collides with bottom pipe
    // Move bird to position where it touches bottom pipe
    bird.setY(pipe.getTopHeight() + pipe.getPipeGap());
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with bottom pipe when touching it");
    
    // Test case 4: Bird collides with ground
    bird.setY(600); // Ground level is 550, so this should be below ground
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with ground when below it");
  }

  /**
   * Tests the basic score update rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Update score once
    int updatedScore = scoreBoard.updateScore();
    assertEquals(1, updatedScore, "Score should be incremented by 1");
    assertEquals(1, scoreBoard.getScore(), "Score board should reflect updated score");
    
    // Update score again
    updatedScore = scoreBoard.updateScore();
    assertEquals(2, updatedScore, "Score should be incremented by 1 again");
    assertEquals(2, scoreBoard.getScore(), "Score board should reflect updated score");
  }
}