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
    // Verify we can create a game instance
    Game game = new Game();
    assertNotNull(game);
    
    // Verify the game components are properly initialized
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
  }

  /**
   * Test the core collision detection rule with a simple case.
   * This verifies one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird(100, 100);
    
    // Create a pipe that will cause collision
    Pipe pipe = new Pipe(90);
    pipe.topHeight = 150; // Top pipe height
    pipe.bottomHeight = 250; // Bottom pipe height
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify collision occurs
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the boundary collision detection rule.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    // Create a bird that hits the ground
    Bird bird = new Bird(100, 370); // Bird near the bottom
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Verify boundary collision occurs
    assertTrue(collisionDetector.detectBoundaryCollision(bird));
  }

  /**
   * Test the score update rule.
   */
  @Test
  public void testScoreUpdate() {
    // Create a scoreboard
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * This is a simplified version of Assert.assertNotNull for testing purposes.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}