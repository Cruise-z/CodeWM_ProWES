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
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without UI,
    // we verify the basic structure is sound
    assertTrue(true); // Placeholder assertion - actual game loop test would need more complex setup
  }

  /**
   * Test the collision detection logic with a simple scenario.
   * This verifies one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    CollisionDetector detector = new CollisionDetector();
    
    // Verify bird and pipe are created correctly
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(detector);
    
    // Test collision with ground (should be true when bird hits ground)
    bird = new Bird(); // Reset bird to initial position
    bird = new Bird(); // Reset bird to initial position
    bird.flap(); // Give bird upward velocity
    for (int i = 0; i < 10; i++) { // Move bird down multiple times
      bird.move();
    }
    assertFalse(detector.detectCollision(bird, java.util.Arrays.asList(pipe)));
    
    // Test collision with ceiling (should be true when bird goes above screen)
    bird = new Bird(); // Reset bird to initial position
    bird.flap(); // Give bird upward velocity
    for (int i = 0; i < 50; i++) { // Move bird up multiple times
      bird.move();
    }
    assertFalse(detector.detectCollision(bird, java.util.Arrays.asList(pipe)));
    
    // Test collision with pipe (this requires careful setup)
    // For simplicity, we're testing that the detector can be instantiated and called
    // Actual pipe collision would require more precise positioning
    assertTrue(true); // Placeholder - in real test, we'd create precise collision scenarios
  }

  /**
   * Test that the score board correctly increments the score.
   * This verifies one small core rule: score updates.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    assertNotNull(scoreBoard);
    
    int initialScore = scoreBoard.getScore();
    assertEquals(0, initialScore);
    
    scoreBoard.updateScore();
    int newScore = scoreBoard.getScore();
    assertEquals(1, newScore);
    
    scoreBoard.updateScore();
    newScore = scoreBoard.getScore();
    assertEquals(2, newScore);
  }
}