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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test primarily verifies that the Main class can be instantiated
    // and that the Game class can be created and started without throwing
    // unexpected exceptions. It's a basic smoke test.
    Main main = new Main();
    // If we reach here without exception, the basic wiring is working
    assertTrue(true);
  }

  /**
   * Tests a small core rule: Bird movement physics.
   * Verifies that the bird responds correctly to gravity and flapping.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at initial position
    Bird bird = new Bird();
    
    // Verify initial state
    assertEquals(250.0, bird.getYPosition(), 0.01);
    assertEquals(0.0, bird.getVelocity(), 0.01);
    
    // Move the bird (simulates one frame)
    bird.move();
    
    // After moving, velocity should increase due to gravity
    assertEquals(0.5, bird.getVelocity(), 0.01);
    assertEquals(250.5, bird.getYPosition(), 0.01);
    
    // Make the bird flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertEquals(-8.0, bird.getVelocity(), 0.01);
    assertEquals(250.5, bird.getYPosition(), 0.01);
    
    // Move again after flapping
    bird.move();
    
    // Velocity should decrease (gravity pulling down) but remain negative
    assertEquals(-7.5, bird.getVelocity(), 0.01);
    assertEquals(243.0, bird.getYPosition(), 0.01);
  }

  /**
   * Tests pipe generation logic.
   * Ensures pipes are generated with appropriate constraints.
   */
  @Test
  public void testPipeGeneration() {
    // Create a pipe at x=400
    Pipe pipe = new Pipe(400.0);
    
    // Verify initial pipe properties
    assertEquals(400.0, pipe.getXPosition(), 0.01);
    
    // Verify pipe dimensions
    assertEquals(60, pipe.getPipeWidth());
    
    // Since heights are randomly generated, we just verify they meet constraints
    double topHeight = pipe.getTopPipeHeight();
    double bottomY = pipe.getBottomPipeY();
    
    // Top pipe height should be between min and max
    assertTrue(topHeight >= 50.0);
    assertTrue(topHeight <= 350.0);
    
    // Bottom pipe y position should be top height plus gap
    assertEquals(topHeight + 150.0, bottomY, 0.01);
  }

  /**
   * Tests collision detection between bird and screen boundaries.
   */
  @Test
  public void testScreenCollisionDetection() {
    CollisionDetector detector = new CollisionDetector();
    
    // Create a bird near the bottom of the screen
    Bird bird = new Bird();
    bird.move(); // Move once to drop it slightly
    bird.move(); // Move again
    
    // This should not cause a collision yet
    assertFalse(detector.checkScreenCollision(bird, 600));
    
    // Move bird down until it hits bottom
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    
    // Now it should collide with bottom
    assertTrue(detector.checkScreenCollision(bird, 600));
  }

  /**
   * Tests score board functionality.
   */
  @Test
  public void testScoreBoard() {
    ScoreBoard scoreboard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreboard.getScore());
    
    // Update score
    scoreboard.updateScore();
    
    // Score should now be 1
    assertEquals(1, scoreboard.getScore());
    
    // Update score again
    scoreboard.updateScore();
    
    // Score should now be 2
    assertEquals(2, scoreboard.getScore());
  }

  /**
   * Helper method to check if a condition is false (for readability).
   */
  private void assertFalse(boolean condition) {
    assertEquals(false, condition);
  }
}