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
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we verify the basic setup works by checking component instantiation
    Bird bird = new Bird();
    Pipe pipe = new Pipe(400.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify basic functionality of individual components
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
    
    // Test bird movement
    double initialY = bird.getYPosition();
    bird.move();
    assertTrue(bird.getYPosition() > initialY, "Bird should move downward due to gravity");
    
    // Test pipe movement
    double initialX = pipe.getXPosition();
    pipe.move();
    assertTrue(pipe.getXPosition() < initialX, "Pipe should move leftward");
    
    // Test pipe generation
    pipe.generate();
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 350,
        "Top pipe height should be within valid range");
    
    // Test collision detection with no collision (simple case)
    assertFalse(collisionDetector.detectCollision(bird, pipe),
        "No collision should occur with default positions");
    
    // Test score board
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    int newScore = scoreBoard.updateScore();
    assertEquals(1, newScore, "Score should increment by 1");
    assertEquals(1, scoreBoard.getScore(), "Score should be updated");
  }
}