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
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the core dependency injection and initialization flow.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    // Verify that the game can be created without throwing exceptions
    assertNotNull(game);
    
    // Verify that the game components are properly initialized
    assertNotNull(game.bird);
    assertNotNull(game.pipes);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This validates the collision detection logic works correctly.
   */
  @Test
  public void testPipeCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    
    // Move bird to a position where it should collide with the pipe
    bird.move(); // Apply gravity to move bird down
    
    // Adjust pipe position so that bird would collide
    pipe = new Pipe(50.0); // Position pipe close to bird's x position
    
    CollisionDetector detector = new CollisionDetector();
    
    // Act
    boolean collision = detector.checkPipeCollision(bird, pipe);
    
    // Assert
    assertTrue("Bird should collide with pipe when close enough", collision);
  }

  /**
   * Tests a small core rule: ground collision detection.
   * This validates the collision detection logic works correctly for ground.
   */
  @Test
  public void testGroundCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    CollisionDetector detector = new CollisionDetector();
    
    // Move bird down to ground level
    for (int i = 0; i < 100; i++) {
      bird.move();
    }
    
    // Act
    boolean collision = detector.checkGroundCollision(bird);
    
    // Assert
    assertTrue("Bird should collide with ground when it reaches the bottom", collision);
  }

  /**
   * Tests a small core rule: ceiling collision detection.
   * This validates the collision detection logic works correctly for ceiling.
   */
  @Test
  public void testCeilingCollisionDetection() {
    // Arrange
    Bird bird = new Bird();
    CollisionDetector detector = new CollisionDetector();
    
    // Move bird up to ceiling level
    bird = new Bird();
    bird.flap(); // Make bird go up
    
    // Act
    boolean collision = detector.checkCeilingCollision(bird);
    
    // Assert
    assertTrue("Bird should collide with ceiling when it reaches the top", collision);
  }

  /**
   * Tests a small core rule: score updates when bird passes a pipe.
   * This validates the score board functionality.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    ScoreBoard scoreboard = new ScoreBoard();
    
    // Act
    scoreboard.updateScore();
    
    // Assert
    assertEquals("Score should be incremented by 1", 1, scoreboard.getScore());
  }
}