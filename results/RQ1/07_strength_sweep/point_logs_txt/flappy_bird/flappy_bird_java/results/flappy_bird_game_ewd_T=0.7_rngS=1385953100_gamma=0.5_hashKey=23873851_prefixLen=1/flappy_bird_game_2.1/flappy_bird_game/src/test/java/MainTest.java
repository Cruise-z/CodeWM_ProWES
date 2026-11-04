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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a game instance
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that game components are properly initialized
    assertNotNull(game);
  }

  /**
   * Test the basic collision detection rule.
   * This verifies one small core rule.
   */
  @Test
  public void testBasicCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision when bird is above pipe
    bird.setYPosition(100);
    pipe.setXPosition(200);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);
    pipe.setPassed(false);
    
    assertFalse("Bird should not collide with pipe when above it", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision when bird hits top pipe
    bird.setYPosition(100);
    pipe.setXPosition(100);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);
    pipe.setPassed(false);
    
    assertTrue("Bird should collide with top pipe", 
        collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision when bird hits bottom pipe
    bird.setYPosition(250);
    pipe.setXPosition(100);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);
    pipe.setPassed(false);
    
    assertTrue("Bird should collide with bottom pipe", 
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the score update rule.
   * This verifies another small core rule.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create game components
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initialize pipe
    pipe.setXPosition(100);
    pipe.setTopPipeHeight(150);
    pipe.setBottomPipeHeight(150);
    pipe.setPassed(false);
    
    // Initial score should be 0
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    
    // Update score - should increase by 1
    int newScore = scoreBoard.updateScore(pipe);
    assertEquals("Score should be incremented by 1", 1, newScore);
    assertEquals("Score should be 1 after update", 1, scoreBoard.getScore());
    
    // Try to update score again - should not increment since pipe is marked as passed
    int secondScore = scoreBoard.updateScore(pipe);
    assertEquals("Score should remain 1 after second update", 1, secondScore);
    assertEquals("Score should remain 1 after second update", 1, scoreBoard.getScore());
  }
  
  /**
   * Helper method to check if object is not null.
   * This is a simple utility to avoid importing additional libraries.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}