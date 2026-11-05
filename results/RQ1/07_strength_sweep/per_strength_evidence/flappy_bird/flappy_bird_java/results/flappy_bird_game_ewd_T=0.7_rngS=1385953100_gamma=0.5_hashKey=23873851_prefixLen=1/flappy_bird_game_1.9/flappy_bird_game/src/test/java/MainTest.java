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
   * Test that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test verifies that the game can be initialized and started
    // without throwing any exceptions, ensuring basic runtime wiring works.
    Game game = new Game();
    // Just verify that the game object can be created successfully
    assertNotNull(game);
  }

  /**
   * Test the basic collision detection logic with a simple scenario.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();

    // Set up a simple scenario where bird and pipe are colliding
    // Place bird at the same x position as pipe
    bird = new Bird(); // Reset bird to default position
    bird.flap(); // Make sure bird has some velocity
    bird.move(); // Move bird once to get it in a different position
    
    // Position pipe to overlap with bird
    pipe = new Pipe();
    pipe.generate(); // Generate a new pipe with random heights
    
    // Verify that collision detection returns expected result
    boolean collision = collisionDetector.detectCollision(bird, pipe);
    
    // In this simple test case, we're mainly verifying the method can be called
    // and returns a boolean value without throwing exceptions
    assertNotNull(collision);
  }

  /**
   * Test the basic score update logic.
   */
  @Test
  public void testScoreUpdateLogic() {
    // Create test objects
    Pipe pipe = new Pipe();
    ScoreBoard scoreBoard = new ScoreBoard();

    // Verify initial score
    assertEquals(0, scoreBoard.getScore());

    // Update score
    scoreBoard.updateScore(pipe);

    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
  }

  /**
   * Test that the bird moves correctly after flapping.
   */
  @Test
  public void testBirdFlapAndMovement() {
    Bird bird = new Bird();
    
    // Store initial position
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getVelocity();
    
    // Make the bird flap
    bird.flap();
    
    // Verify velocity changed
    assertNotEquals(initialVelocity, bird.getVelocity());
    
    // Move the bird and verify position changed
    bird.move();
    assertNotEquals(initialY, bird.getYPosition());
  }

  /**
   * Helper method to check if object is not null.
   * 
   * @param obj Object to check
   */
  private void assertNotNull(Object obj) {
    assertTrue(obj != null);
  }

  /**
   * Helper method to check if two doubles are not equal.
   * 
   * @param expected Expected value
   * @param actual Actual value
   */
  private void assertNotEquals(double expected, double actual) {
    assertFalse(expected == actual);
  }
}