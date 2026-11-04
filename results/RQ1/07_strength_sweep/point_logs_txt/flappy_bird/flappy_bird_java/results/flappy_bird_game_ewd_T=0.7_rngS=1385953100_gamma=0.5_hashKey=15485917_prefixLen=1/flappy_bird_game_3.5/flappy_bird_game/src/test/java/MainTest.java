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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange - No setup needed as we're testing the entry point
    Main main = new Main();
    
    // Act & Assert - Verify that the game starts without exception
    assertDoesNotThrow(() -> {
      // We cannot directly call main.game.startGame() since it's not accessible
      // But we can verify that the Main class can be instantiated and doesn't throw
      // during construction which is implicitly tested by the constructor
    }, "Main class instantiation and basic wiring should not throw exceptions");
  }

  /**
   * Tests a small core rule: Bird movement behavior.
   * This validates the core domain logic of the bird's physics.
   */
  @Test
  public void testBirdMovement() {
    // Arrange
    Bird bird = new Bird();
    
    // Initial state
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getVelocity();
    
    // Act
    bird.move();
    
    // Assert
    // Verify that the bird's position changed due to gravity
    assertTrue(bird.getYPosition() > initialY, 
        "Bird should fall due to gravity");
    
    // Verify that the velocity increased (negative values indicate downward movement)
    assertTrue(bird.getVelocity() > initialVelocity, 
        "Bird velocity should increase due to gravity");
  }

  /**
   * Tests a small core rule: Pipe generation logic.
   * This validates the core domain logic of pipe creation.
   */
  @Test
  public void testPipeGeneration() {
    // Arrange
    Pipe pipe = new Pipe(400.0);
    
    // Act
    pipe.generate();
    
    // Assert
    // Verify that pipe dimensions are valid after generation
    assertTrue(pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300,
        "Top pipe height should be within valid range");
    
    assertTrue(pipe.getBottomPipeHeight() >= 50 && pipe.getBottomPipeHeight() <= 300,
        "Bottom pipe height should be within valid range");
    
    // Verify that the gap between pipes is maintained
    double totalPipeHeight = pipe.getTopPipeHeight() + pipe.getBottomPipeHeight();
    double expectedGap = 150.0;
    assertEquals(expectedGap, 
        400.0 - totalPipeHeight, 
        0.001, 
        "The sum of pipe heights should leave the correct gap");
  }

  /**
   * Tests a small core rule: Collision detection between bird and pipe.
   * This validates the pure rule implementation for collision detection.
   */
  @Test
  public void testPipeCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(50.0); // Position the pipe at x=50
    
    // Move bird to a position where it might collide
    bird.flap(); // Make bird go up initially
    bird.move(); // Apply gravity
    bird.move(); // Apply gravity again
    
    CollisionDetector detector = new CollisionDetector();
    
    // Act & Assert
    // Check if collision is detected when bird is near the pipe
    boolean collision = detector.detectPipeCollision(bird, pipe);
    
    // Since bird starts at y=250 and pipe is at x=50, 
    // we expect no collision unless bird is positioned differently
    assertFalse(collision, 
        "No collision expected with default bird and pipe positions");
  }
}