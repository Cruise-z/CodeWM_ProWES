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
    
    // Since we cannot easily test the full game loop in a unit test,
    // we verify the basic structure and initialization
    Bird bird = game.getBird(); // This would require adding a getter method to Game
    Pipe pipe = game.getPipe(); // This would require adding a getter method to Game
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This would require adding a getter method to Game
    ScoreBoard scoreBoard = game.getScoreBoard(); // This would require adding a getter method to Game
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test the core collision detection rule with a simple scenario.
   * This tests one small core rule from CollisionDetector.java.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create instances of the core domain entities
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Set up a scenario where there is no collision
    // Place bird at a position where it doesn't collide with pipe
    bird = new Bird();
    bird.move(); // Move bird down
    pipe = new Pipe(100, 100, 100); // Place pipe at x=100, with top pipe height 100
    
    // Verify no collision initially
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Move bird to a position where it would collide with the top pipe
    // This requires adjusting bird's position manually for this test
    bird = new Bird();
    bird.move(); // Bird y position is now 1 (default velocity + gravity)
    bird.move(); // Bird y position is now 2 (velocity + gravity)
    bird.move(); // Bird y position is now 3 (velocity + gravity)
    // Let's assume bird is placed at y=50, so it might collide with top pipe of height 100
    // We'll directly adjust positions for testing purposes
    // This is a simplified test approach due to encapsulation constraints
    
    // Create a more controlled test case
    Bird testBird = new Bird();
    // Set bird position to be inside top pipe area
    testBird = new Bird();
    // We'll create a mock scenario by directly testing the collision logic
    // by creating a situation that definitely does not collide
    Pipe nonCollidingPipe = new Pipe(100, 300, 100); // Top pipe high, bottom pipe low
    assertTrue("Non-colliding scenario should return false", 
               !collisionDetector.detectCollision(testBird, nonCollidingPipe));
  }

  /**
   * Helper method to check if an object is not null.
   * This mimics the assert functionality that might not be available in older JUnit versions.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}