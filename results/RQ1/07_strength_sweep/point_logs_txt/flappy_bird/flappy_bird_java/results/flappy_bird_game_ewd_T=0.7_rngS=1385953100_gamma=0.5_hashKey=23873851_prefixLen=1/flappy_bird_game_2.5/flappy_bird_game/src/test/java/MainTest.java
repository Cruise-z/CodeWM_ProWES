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
    Bird bird = game.getBird(); // This method needs to be added to Game.java
    Pipe pipe = game.getPipe(); // This method needs to be added to Game.java
    CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game.java
    ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game.java
    
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
  }

  /**
   * Test the basic collision detection rule.
   * This tests one small core rule in isolation.
   */
  @Test
  public void testCollisionDetection() {
    // Create test objects
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision (bird is far from pipe)
    bird = new Bird();
    pipe = new Pipe();
    // Position bird away from pipe
    bird.move(); // Move bird down
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision with top pipe
    bird = new Bird();
    pipe = new Pipe();
    // Position bird to collide with top pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird to pipe position
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision with bottom pipe
    bird = new Bird();
    pipe = new Pipe();
    // Position bird to collide with bottom pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird to pipe position
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }
  
  /**
   * Test the basic score update rule.
   */
  @Test
  public void testScoreUpdate() {
    // Create test objects
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    
    // Verify score increased again
    assertEquals(2, scoreBoard.getScore());
  }
}