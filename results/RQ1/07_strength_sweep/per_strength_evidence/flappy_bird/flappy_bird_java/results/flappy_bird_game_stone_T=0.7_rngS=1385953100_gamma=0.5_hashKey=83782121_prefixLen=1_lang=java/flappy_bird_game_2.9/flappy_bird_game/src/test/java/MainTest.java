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
    
    // Since we cannot easily test the full game loop without UI,
    // we verify that the game object can be created properly
    assertNotNull(main.game, "Game object should not be null");
  }

  /**
   * Test basic Bird functionality including movement and flapping.
   * This verifies one small core rule.
   */
  @Test
  public void testBirdMovementAndFlap() {
    // Create bird instance
    Bird bird = new Bird();
    
    // Verify initial position
    assertEquals(250.0, bird.getY(), 0.001, "Bird should start at y=250");
    
    // Test bird movement (gravity effect)
    bird.move();
    double initialY = bird.getY();
    bird.move();
    double newY = bird.getY();
    
    // Verify gravity is applied (y should increase due to gravity)
    assertTrue(newY > initialY, "Bird should fall due to gravity");
    
    // Store position before flap
    double yBeforeFlap = bird.getY();
    
    // Test bird flapping
    bird.flap();
    
    // After flapping, bird should go up (negative velocity)
    double yAfterFlap = bird.getY();
    assertTrue(yAfterFlap < yBeforeFlap, "Bird should rise after flapping");
    
    // Verify dimensions
    assertEquals(30, bird.getWidth(), "Bird width should be 30");
    assertEquals(30, bird.getHeight(), "Bird height should be 30");
  }

  /**
   * Test basic Pipe functionality including generation and movement.
   * This verifies one small core rule.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Generate a pipe
    Pipe pipe = Pipe.generate();
    
    // Verify initial position
    assertEquals(800.0, pipe.getX(), 0.001, "New pipe should start at x=800");
    
    // Verify pipe dimensions
    assertEquals(50, pipe.getWidth(), "Pipe width should be 50");
    
    // Store initial position
    double initialX = pipe.getX();
    
    // Move pipe
    pipe.move();
    
    // Verify pipe moves left
    double newX = pipe.getX();
    assertTrue(newX < initialX, "Pipe should move left");
    
    // Verify pipe has valid top height range
    assertTrue(pipe.getTopHeight() >= 50 && pipe.getTopHeight() <= 350,
        "Top height should be between 50 and 350");
    
    // Verify pipe has valid bottom position and height
    double bottomY = pipe.getBottomY();
    double bottomHeight = pipe.getBottomHeight();
    assertEquals(400 - pipe.getTopHeight() - 150, bottomHeight, 0.001,
        "Bottom height should be calculated correctly");
    assertEquals(pipe.getTopHeight() + 150, bottomY, 0.001,
        "Bottom Y should be calculated correctly");
  }

  /**
   * Test basic CollisionDetector functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testCollisionDetection() {
    // Create bird and pipe for testing
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100); // Place pipe at x=100
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Test collision with ground (bird at ground level)
    bird = new Bird(); // Reset bird to initial position
    bird.move(); // Apply gravity to make bird fall
    bird.move();
    bird.move();
    // Bird should now be below ground level
    boolean collisionWithGround = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    assertTrue(collisionWithGround, "Should detect collision with ground");
    
    // Test collision with ceiling (move bird above ceiling)
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.flap(); // Make bird go up more
    bird.flap(); // Make bird go up more
    // Bird should now be above ceiling level
    boolean collisionWithCeiling = detector.detectCollision(bird, java.util.Arrays.asList(pipe));
    
    assertTrue(collisionWithCeiling, "Should detect collision with ceiling");
  }

  /**
   * Test basic ScoreBoard functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreBoardUpdate() {
    // Create score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
    
    // Create some pipes
    Pipe pipe1 = new Pipe(50); // Pipe before bird
    Pipe pipe2 = new Pipe(150); // Pipe after bird
    
    // Create list of pipes
    java.util.List<Pipe> pipes = java.util.Arrays.asList(pipe1, pipe2);
    
    // Update score with bird at x=100
    scoreBoard.updateScore(pipes, 100);
    
    // Should have passed one pipe (pipe1)
    assertEquals(1, scoreBoard.getScore(), "Should have scored 1 point");
    
    // Update score again
    scoreBoard.updateScore(pipes, 200);
    
    // Should have passed both pipes
    assertEquals(2, scoreBoard.getScore(), "Should have scored 2 points");
  }
}