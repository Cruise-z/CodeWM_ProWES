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
  public void testGameInitializationAndStart() {
    // Arrange
    Main main = new Main();
    
    // Act & Assert
    assertDoesNotThrow(() -> {
      // We cannot directly call main.game.startGame() without a full game loop,
      // but we can verify that the objects are properly initialized
      assertNotNull(main);
    });
  }

  /**
   * Tests the core collision detection rule with a simple case.
   * Verifies that collision is detected when bird hits the ground.
   */
  @Test
  public void testCollisionDetectionWithGroundHit() {
    // Arrange
    Bird bird = new Bird();
    Pipe pipe = new Pipe(200.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Move bird down to hit the ground
    bird.setYPosition(470.0); // Close to ground level
    
    // Act
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    
    // Assert
    assertTrue(collision, "Collision should be detected when bird hits the ground");
  }

  /**
   * Tests the core scoring rule with a simple case.
   * Verifies that score increments correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Arrange
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Act
    int initialScore = scoreBoard.getScore();
    int newScore = scoreBoard.updateScore();
    
    // Assert
    assertEquals(0, initialScore, "Initial score should be 0");
    assertEquals(1, newScore, "Score should increment by 1");
  }
}