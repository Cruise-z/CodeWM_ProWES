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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Verify that the bird component exists
    Bird bird = game.getBird(); // Assuming getter method exists
    assertNotNull(bird);
    
    // Verify that the pipe component exists
    Pipe pipe = game.getPipe(); // Assuming getter method exists
    assertNotNull(pipe);
    
    // Verify that the collision detector component exists
    CollisionDetector collisionDetector = game.getCollisionDetector(); // Assuming getter method exists
    assertNotNull(collisionDetector);
    
    // Verify that the score board component exists
    ScoreBoard scoreBoard = game.getScoreBoard(); // Assuming getter method exists
    assertNotNull(scoreBoard);
  }

  /**
   * Test the core collision detection rule with a simple case.
   * This verifies one small core rule.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where there is no collision
    bird.move(); // Move bird to default position
    pipe.move(); // Move pipe to default position
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position that should cause collision
    // Place bird at the same x position as pipe but above the top pipe
    bird = new Bird();
    bird.move(); // Move bird to default position
    bird.move(); // Move again to lower position
    
    // Set pipe to a position that might collide with bird
    pipe = new Pipe(100, 100, 200, 150, 3); // x=100, top=100, bottom=200, gap=150, speed=3
    
    // Check for collision - this should return true
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Test the score update functionality.
   */
  @Test
  public void testScoreUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    assertEquals(0, scoreBoard.getScore());
    
    int updatedScore = scoreBoard.updateScore();
    assertEquals(1, updatedScore);
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Helper method to verify non-null objects.
   * This simulates a basic assertion since JUnit doesn't have assertNotNULL.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}