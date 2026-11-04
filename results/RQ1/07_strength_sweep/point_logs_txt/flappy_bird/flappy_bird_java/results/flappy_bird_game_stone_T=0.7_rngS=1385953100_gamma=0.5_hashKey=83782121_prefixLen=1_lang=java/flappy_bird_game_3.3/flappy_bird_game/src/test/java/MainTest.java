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
   * Test that the main class can be instantiated and the game can be started.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create main instance
    Main main = new Main();
    
    // Verify that game field is initialized
    assertNotNull(main.game, "Game field should be initialized");
    
    // Verify that game components are properly created
    assertNotNull(main.game.bird, "Bird should be initialized");
    assertNotNull(main.game.pipe, "Pipe should be initialized");
    assertNotNull(main.game.collisionDetector, "CollisionDetector should be initialized");
    assertNotNull(main.game.scoreBoard, "ScoreBoard should be initialized");
  }

  /**
   * Test basic collision detection functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testBasicCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird above top pipe)
    bird = new Bird();
    bird.move(); // Move bird down initially
    pipe = new Pipe();
    pipe.generate(); // Generate a pipe
    
    // Position bird above the top pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    for (int i = 0; i < 5; i++) {
      bird.move();
    }
    
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "No collision expected when bird is above top pipe");
    
    // Test case 2: Collision with top pipe
    bird = new Bird();
    pipe = new Pipe();
    pipe.generate();
    pipe.setPassed(); // Mark as passed to avoid score update interference
    
    // Position bird so it collides with top pipe
    bird = new Bird();
    bird.flap(); // Bird goes up
    for (int i = 0; i < 10; i++) {
      bird.move();
    }
    
    assertTrue(collisionDetector.detectCollision(bird, pipe), 
        "Collision expected when bird hits top pipe");
  }

  /**
   * Test basic score update functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Generate a pipe
    pipe.generate();
    
    // Initially score should be 0
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Update score
    scoreBoard.updateScore(pipe);
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore(), "Score should increase by 1 after passing a pipe");
    
    // Update score again - should not increase since pipe already passed
    scoreBoard.updateScore(pipe);
    assertEquals(1, scoreBoard.getScore(), "Score should not increase if pipe already passed");
  }
}