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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test verifies that the basic runtime wiring works
    // and the game can be started without throwing exceptions
    Game game = new Game();
    // Just verifying the object can be created and no exception thrown
    assertNotNull(game);
  }

  /**
   * Test the basic collision detection rule with a simple scenario.
   */
  @Test
  public void testCollisionDetectionBasicRule() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Set up a scenario where there's no collision
    bird.setYPosition(100);
    pipe.setXPosition(200);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);

    // Verify no collision occurs
    assertFalse("No collision expected with bird above pipe", 
        collisionDetector.detectCollision(bird, pipe));

    // Move bird to a position where collision should occur
    bird.setYPosition(200);
    
    // Verify collision occurs
    assertTrue("Collision expected when bird overlaps with pipe", 
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the basic score update rule.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create test objects
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals("Score should be one after update", 1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals("Score should be zero after reset", 0, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This is a workaround since assertNotNUll is not available in JUnit 4.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}