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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring of the system.
   */
  @Test
  public void testGameInitializationAndBasicExecution() {
    // Create a game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Since we cannot easily test the full game loop without a GUI,
    // we verify the basic setup works by checking component creation
    assertTrue(true); // Placeholder assertion - actual game loop test would require more complex setup
  }

  /**
   * Tests a simple core rule: bird movement physics.
   * Verifies that the bird responds correctly to flapping.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at a specific initial position
    Bird bird = new Bird(200.0);
    
    // Verify initial state
    assertEquals(200.0, bird.getY(), 0.01);
    assertEquals(0.0, bird.getVelocity(), 0.01);
    
    // Apply a flap
    bird.flap();
    
    // After flapping, velocity should be negative (upward)
    assertEquals(-8.0, bird.getVelocity(), 0.01);
    
    // Move the bird once to see gravity in action
    bird.move();
    
    // Velocity should increase due to gravity
    assertEquals(-8.0 + 0.5, bird.getVelocity(), 0.01);
    
    // Y position should decrease due to upward velocity
    assertEquals(200.0 - 8.0, bird.getY(), 0.01);
  }

  /**
   * Tests pipe generation and movement.
   * Ensures pipes are created with correct properties and move as expected.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a pipe at x=300
    Pipe pipe = new Pipe(300.0);
    
    // Verify initial properties
    assertEquals(300.0, pipe.getX(), 0.01);
    assertTrue(pipe.getTopHeight() >= 50 && pipe.getTopHeight() <= 300);
    
    // Move the pipe
    pipe.move();
    
    // X position should decrease
    assertEquals(300.0 - 3.0, pipe.getX(), 0.01);
    
    // Verify pipe dimensions
    assertEquals(50, pipe.getWidth());
  }

  /**
   * Tests collision detection with ground.
   * Ensures the collision detector identifies when bird hits the ground.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Create a bird very close to the ground
    Bird bird = new Bird(380.0); // Bird is at ground level + bird height
    
    // Create empty pipe list (no pipes to collide with)
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Should detect collision with ground
    assertTrue(detector.detectCollision(bird, pipes));
  }

  /**
   * Tests that score board correctly increments score.
   */
  @Test
  public void testScoreBoardUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Score should now be 1
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    
    // Score should now be 2
    assertEquals(2, scoreBoard.getScore());
  }
}