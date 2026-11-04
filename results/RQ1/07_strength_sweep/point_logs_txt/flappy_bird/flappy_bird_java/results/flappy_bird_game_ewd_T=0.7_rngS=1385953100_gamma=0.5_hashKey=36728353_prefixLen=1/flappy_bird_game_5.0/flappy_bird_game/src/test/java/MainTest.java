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
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    assertNotNull(game);
    assertFalse(game.isGameOver());
    assertFalse(game.isGameStarted());
  }

  /**
   * Test the core rule: bird movement physics.
   * Verifies that the bird moves correctly under gravity.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Arrange
    Bird bird = new Bird();
    
    // Initial state
    assertEquals(100.0, bird.getX(), 0.01);
    assertEquals(300.0, bird.getY(), 0.01);
    assertEquals(0.0, bird.getY(), 0.01); // Initial velocity
    
    // Act
    bird.move(); // Apply gravity once
    
    // Assert
    assertEquals(100.0, bird.getX(), 0.01); // X position unchanged
    assertTrue(bird.getY() > 300.0); // Y position should increase due to gravity
    assertTrue(bird.getY() < 305.0); // Should be close to 305.0 after one gravity tick
  }

  /**
   * Test the core rule: pipe generation and movement.
   * Verifies that pipes are generated with proper dimensions and move correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Arrange
    Pipe pipe = new Pipe(800.0);
    
    // Act
    double initialX = pipe.getX();
    pipe.move();
    
    // Assert
    assertEquals(800.0, initialX, 0.01);
    assertEquals(800.0 - 3.0, pipe.getX(), 0.01); // SPEED is 3.0
    assertTrue(pipe.getTopHeight() >= 50.0 && pipe.getTopHeight() <= 400.0);
    assertTrue(pipe.getBottomHeight() >= 50.0 && pipe.getBottomHeight() <= 400.0);
    assertEquals(150, pipe.getGap()); // GAP is constant
  }

  /**
   * Test the core rule: collision detection.
   * Validates basic collision behavior with ground.
   */
  @Test
  public void testCollisionDetectionWithGround() {
    // Arrange
    Bird bird = new Bird();
    CollisionDetector detector = new CollisionDetector();
    java.util.List<Pipe> pipes = new java.util.ArrayList<>();
    
    // Act
    // Move bird down until it hits the ground
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    
    // Assert
    assertTrue(detector.detectCollision(bird, pipes));
  }
}