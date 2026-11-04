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
   */
  @Test
  public void testGameInitializationAndStart() {
    // Given: A new game instance
    Game game = new Game();
    
    // When: The game is started
    game.startGame();
    
    // Then: The game should be running
    assertTrue(game.isRunning());
  }

  /**
   * Test the basic collision detection rule.
   * Ensures that collision detection works correctly for a simple case.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Given: A bird and a pipe that are colliding
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    
    // Position the bird to collide with the top pipe
    bird = new Bird();
    bird flap(); // Make bird go up
    bird.move(); // Move bird down to hit top pipe
    
    // Adjust pipe position to create collision
    pipe = new Pipe();
    pipe.setXPosition(100); // Set pipe close to bird
    pipe.setTopPipeHeight(100); // Make top pipe short enough to collide
    
    CollisionDetector detector = new CollisionDetector();
    
    // When: We check for collision
    boolean collisionDetected = detector.detectCollision(bird, pipe);
    
    // Then: Collision should be detected
    assertTrue(collisionDetected);
  }

  /**
   * Test that the score board updates correctly when the bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Given: A game with a bird and pipe
    Game game = new Game();
    
    // Simulate bird passing the pipe
    game.getBird().move(); // Move bird
    game.getPipe().setPassed(); // Mark pipe as passed
    game.getScoreBoard().updateScore(); // Update score
    
    // When: Getting the score
    int score = game.getScore();
    
    // Then: Score should be incremented
    assertEquals(1, score);
  }
}