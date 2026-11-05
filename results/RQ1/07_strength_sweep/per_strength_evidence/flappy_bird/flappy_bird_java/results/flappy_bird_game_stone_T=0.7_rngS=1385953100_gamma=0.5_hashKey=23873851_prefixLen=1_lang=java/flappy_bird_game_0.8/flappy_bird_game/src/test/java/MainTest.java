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
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    
    // Verify that bird is initialized
    Bird bird = game.getBird(); // Assuming getter method exists in Game class
    assertNotNull(bird);
    
    // Verify that pipe is initialized
    Pipe pipe = game.getPipe(); // Assuming getter method exists in Game class
    assertNotNull(pipe);
    
    // Verify that collision detector is initialized
    CollisionDetector collisionDetector = game.getCollisionDetector(); // Assuming getter method exists
    assertNotNull(collisionDetector);
    
    // Verify that score board is initialized
    ScoreBoard scoreBoard = game.getScoreBoard(); // Assuming getter method exists
    assertNotNull(scoreBoard);
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This tests one small core rule.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create instances of game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where there should be no collision
    bird.setXPosition(100); // Set bird position
    bird.setYPosition(300);
    pipe.setXPosition(150); // Set pipe position
    pipe.setTopPipeHeight(200);
    pipe.setBottomPipeHeight(300);
    pipe.setGapSize(150);
    
    // Check that no collision occurs in this scenario
    assertFalse("No collision expected with current positions",
        collisionDetector.detectCollision(bird, pipe));
    
    // Set up a scenario where there should be a collision
    bird.setXPosition(120); // Move bird closer to pipe
    bird.setYPosition(250);
    
    // Check that collision occurs in this scenario
    assertTrue("Collision expected with adjusted positions",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the core score update rule with a simple scenario.
   * This tests one small core rule.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create instances of game components
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initially, score should be zero
    assertEquals("Initial score should be zero", 0, scoreBoard.getScore());
    
    // Update score when passing a pipe
    int newScore = scoreBoard.updateScore(pipe);
    
    // Score should now be 1
    assertEquals("Score should be incremented to 1", 1, newScore);
    
    // Update score again - should not increment since pipe already marked as passed
    int finalScore = scoreBoard.updateScore(pipe);
    
    // Score should still be 1
    assertEquals("Score should remain 1 after second update", 1, finalScore);
  }

  // Helper method to check if object is not null
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}