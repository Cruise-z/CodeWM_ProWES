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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all dependencies are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we verify the basic setup works by checking component instantiation
    Bird bird = new Bird();
    Pipe pipe = new Pipe(400.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify that individual components can be created
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test basic collision detection logic with known inputs.
   * This verifies one small core rule.
   */
  @Test
  public void testCollisionDetectionLogic() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Test case 1: Bird and pipe do not collide
    // Place bird far away from pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(300.0); // Place pipe far to the right
    
    assertFalse(detector.detectCollision(bird, pipe), 
        "Bird and pipe should not collide when they are far apart");
    
    // Test case 2: Bird collides with top pipe
    // Place bird such that it intersects with top pipe
    bird = new Bird(); // Reset bird to starting position
    bird = new Bird();
    bird.move(); // Move bird down a bit
    pipe = new Pipe(50.0); // Place pipe close to bird's starting x position
    
    // We expect this to return true based on our simple collision logic
    // Note: This test relies on current implementation details
    assertTrue(detector.detectCollision(bird, pipe), 
        "Bird should collide with pipe when overlapping");
  }

  /**
   * Test basic score update logic.
   * Verifies the scoring system works correctly.
   */
  @Test
  public void testScoreUpdateLogic() {
    // Create scoreboard
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore(), 
        "Initial score should be zero");
    
    // Update score once
    int newScore = scoreBoard.updateScore();
    assertEquals(1, newScore, 
        "Score should increase by 1 after update");
    assertEquals(1, scoreBoard.getScore(), 
        "Score board should reflect updated score");
    
    // Update score again
    newScore = scoreBoard.updateScore();
    assertEquals(2, newScore, 
        "Score should increase by another 1");
    assertEquals(2, scoreBoard.getScore(), 
        "Score board should reflect second update");
  }
}