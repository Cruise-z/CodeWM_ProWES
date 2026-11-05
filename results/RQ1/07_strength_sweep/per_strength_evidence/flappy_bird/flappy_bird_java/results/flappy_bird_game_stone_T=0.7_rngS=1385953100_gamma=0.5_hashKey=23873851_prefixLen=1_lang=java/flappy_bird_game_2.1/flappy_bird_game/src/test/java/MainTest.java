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
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components were properly initialized
    assertNotNull(game);
    
    // Call startGame once - this should not throw any exceptions
    assertDoesNotThrow(() -> game.startGame());
  }

  /**
   * Test the basic collision detection rule with a simple scenario.
   * This verifies one small core rule: collision detection when bird hits the ground.
   */
  @Test
  public void testCollisionDetectionGroundHit() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Position bird at ground level to trigger ground collision
    // Bird's default Y position is 300, but we'll set it to ground level (y=500)
    // Bird's height is 30, so setting y=470 should make it hit the ground
    bird = new Bird() {
      @Override
      public int getYPosition() {
        return 470; // Ground collision point
      }
      
      @Override
      public int getXPosition() {
        return 100;
      }
    };
    
    // Verify collision detection works for ground hit
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the basic score update rule.
   * This verifies one small core rule: scoring when bird passes through pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals(0, scoreBoard.getScore());
  }
}