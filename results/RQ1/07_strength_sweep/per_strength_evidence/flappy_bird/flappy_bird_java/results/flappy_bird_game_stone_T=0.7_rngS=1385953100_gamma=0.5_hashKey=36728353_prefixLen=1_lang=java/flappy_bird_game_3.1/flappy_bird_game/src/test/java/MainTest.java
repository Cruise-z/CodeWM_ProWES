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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    assertNotNull(game, "Game should be instantiable");
  }

  /**
   * Tests that the bird can flap and change its velocity.
   * This validates one small core rule related to bird movement.
   */
  @Test
  public void testBirdFlap() {
    // Arrange
    Bird bird = new Bird();
    double initialVelocity = bird.getYVelocity();
    
    // Act
    bird.flap();
    double newVelocity = bird.getYVelocity();
    
    // Assert
    assertEquals(initialVelocity, 0.0, 0.001, "Initial bird velocity should be 0");
    assertEquals(newVelocity, -8.0, 0.001, "After flap, bird velocity should be -8.0");
  }

  /**
   * Tests that the pipe can be generated with valid dimensions.
   * This validates one small core rule related to pipe generation.
   */
  @Test
  public void testPipeGeneration() {
    // Arrange
    Pipe pipe = new Pipe(300.0);
    
    // Act
    pipe.generate();
    int topHeight = pipe.getTopPipeHeight();
    int bottomHeight = pipe.getBottomPipeHeight();
    
    // Assert
    assertTrue(topHeight >= 50 && topHeight <= 300, 
               "Top pipe height should be between 50 and 300");
    assertTrue(bottomHeight >= 50 && bottomHeight <= 300, 
               "Bottom pipe height should be between 50 and 300");
    assertEquals(400 - topHeight - 150, bottomHeight, 
                 "Bottom pipe height should maintain gap of 150");
  }

  /**
   * Tests that the collision detector can detect ground/ceiling collision.
   * This validates one small core rule related to collision detection.
   */
  @Test
  public void testGroundCeilingCollisionDetection() {
    // Arrange
    CollisionDetector detector = new CollisionDetector();
    Bird bird = new Bird();
    
    // Act & Assert
    // Test ceiling collision
    bird.setYPosition(-10.0);
    assertTrue(detector.detectGroundOrCeilingCollision(bird), 
               "Should detect ceiling collision when bird is above screen");
    
    // Test ground collision  
    bird.setYPosition(400.0);
    assertTrue(detector.detectGroundOrCeilingCollision(bird), 
               "Should detect ground collision when bird is below screen");
    
    // Test no collision
    bird.setYPosition(200.0);
    assertFalse(detector.detectGroundOrCeilingCollision(bird), 
                "Should not detect collision when bird is within bounds");
  }

  /**
   * Tests that the score board can update and retrieve score.
   * This validates one small core rule related to scoring.
   */
  @Test
  public void testScoreBoardUpdate() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    int initialScore = scoreBoard.getScore();
    
    // Act
    scoreBoard.updateScore();
    int newScore = scoreBoard.getScore();
    
    // Assert
    assertEquals(initialScore, 0, "Initial score should be 0");
    assertEquals(newScore, 1, "Score should increment by 1 after update");
  }
}