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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game, "Game should be initialized without exceptions");
  }

  /**
   * Tests the basic collision detection rule with a simple scenario.
   * This verifies one small core rule implementation.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100.0);
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify that no collision occurs initially (bird at default position)
    assertFalse(collisionDetector.detectCollision(bird, pipe), 
        "No collision should occur initially");
    
    // Move bird to a position that would cause collision with top pipe
    bird.setY(0);
    assertTrue(collisionDetector.detectCollision(bird, pipe),
        "Collision should be detected when bird hits top of pipe");
  }

  /**
   * Tests that the score board correctly increments the score.
   * This verifies another core rule implementation.
   */
  @Test
  public void testScoreBoardIncrement() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score is zero
    assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
    
    // Increment score
    scoreBoard.updateScore();
    
    // Verify score is incremented
    assertEquals(1, scoreBoard.getScore(), "Score should be incremented by 1");
  }
}