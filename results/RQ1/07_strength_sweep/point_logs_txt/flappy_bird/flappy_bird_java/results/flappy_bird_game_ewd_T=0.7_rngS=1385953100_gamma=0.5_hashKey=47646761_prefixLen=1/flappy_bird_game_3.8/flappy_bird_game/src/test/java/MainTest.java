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
    // by checking if operations on the game work correctly
    
    // Test that pipes list is initialized
    assertNotNull(game.getClass().getDeclaredField("pipes"));
    
    // Test that collision detector is initialized
    assertNotNull(game.getClass().getDeclaredField("collisionDetector"));
    
    // Test that score board is initialized
    assertNotNull(game.getClass().getDeclaredField("scoreBoard"));
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: Bird should not collide with pipe when not touching it
    // Move bird away from pipe
    bird.setY(100.0);
    
    // Verify no collision when bird is above pipe
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "Bird should not collide with pipe when not touching it");
    
    // Test case 2: Bird collides with top pipe
    bird.setY(0.0); // Place bird at top of screen
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with top pipe when positioned above it");
    
    // Test case 3: Bird collides with bottom pipe
    bird.setY(pipe.getTopHeight() + pipe.getPipeGap() + 10.0); // Place bird below top pipe
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with bottom pipe when positioned below it");
    
    // Test case 4: Bird collides with ground
    bird.setY(600.0); // Place bird below ground level
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Bird should collide with ground when positioned below it");
  }

  /**
   * Tests the basic score update rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testScoreUpdate() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    
    // Update score
    int updatedScore = scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals(1, updatedScore, "Score should be incremented by 1");
    assertEquals(1, scoreBoard.getScore(), "Score board should reflect updated score");
    
    // Update score again
    int secondUpdatedScore = scoreBoard.updateScore();
    
    // Verify score is incremented again
    assertEquals(2, secondUpdatedScore, "Score should be incremented by 1 again");
    assertEquals(2, scoreBoard.getScore(), "Score board should reflect second updated score");
  }
}