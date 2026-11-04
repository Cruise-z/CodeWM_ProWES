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
   * This validates the basic runtime wiring of the system.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Arrange
    Game game = new Game();
    
    // Act & Assert
    assertNotNull(game, "Game should be instantiated successfully");
    assertFalse(game.isGameOver(), "Game should not be gameOver initially");
    assertFalse(game.isGameStarted(), "Game should not be started initially");
  }

  /**
   * Tests the core collision detection rule: bird-ground collision.
   * This validates one small core rule in isolation.
   */
  @Test
  public void testBirdGroundCollisionRule() {
    // Arrange
    Bird bird = new Bird();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set bird position to be at ground level
    bird.setYPosition(370.0); // 400 (ground) - 30 (bird height) = 370
    
    // Act
    boolean collision = collisionDetector.isBirdGroundCollision(bird);
    
    // Assert
    assertTrue(collision, "Bird should collide with ground when at ground level");
  }

  /**
   * Tests the core collision detection rule: bird-ceiling collision.
   * This validates one small core rule in isolation.
   */
  @Test
  public void testBirdCeilingCollisionRule() {
    // Arrange
    Bird bird = new Bird();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set bird position to be above ceiling
    bird.setYPosition(-10.0); // 10 pixels above ceiling
    
    // Act
    boolean collision = collisionDetector.isBirdCeilingCollision(bird);
    
    // Assert
    assertTrue(collision, "Bird should collide with ceiling when above it");
  }

  /**
   * Tests that the score board correctly increments score.
   * This validates one small core rule in isolation.
   */
  @Test
  public void testScoreBoardIncrementRule() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Act
    int initialScore = scoreBoard.getScore();
    int newScore = scoreBoard.updateScore();
    
    // Assert
    assertEquals(0, initialScore, "Initial score should be 0");
    assertEquals(1, newScore, "Score should increment by 1 after update");
  }
}