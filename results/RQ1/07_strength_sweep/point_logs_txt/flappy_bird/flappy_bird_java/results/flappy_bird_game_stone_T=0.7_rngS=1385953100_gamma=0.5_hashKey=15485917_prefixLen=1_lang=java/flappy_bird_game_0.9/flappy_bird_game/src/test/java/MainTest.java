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
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    Game game = new Game();
    
    // Verify that the game has the expected initial state
    assertEquals(0, game.getScore());
    assertNotNull(game.getBird());
    assertNotNull(game.getPipes());
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Create a bird and set its position to collide with a pipe
    Bird bird = game.getBird();
    
    // Create a pipe at a position where collision should occur
    Pipe pipe = new Pipe(50.0); // Position the pipe at x=50
    
    // Set pipe heights to create a collision scenario
    // Top pipe height: 100, Bottom pipe height: 200 (leaving 100px gap)
    pipe.getClass().getDeclaredMethod("setTopPipeHeight", int.class).invoke(pipe, 100);
    pipe.getClass().getDeclaredMethod("setBottomPipeHeight", int.class).invoke(pipe, 200);
    
    // Add the pipe to the game
    game.getPipes().add(pipe);
    
    // Move the bird down so it collides with the top pipe
    bird.getClass().getDeclaredMethod("setYPosition", double.class).invoke(bird, 90.0);
    
    // Check that collision is detected
    CollisionDetector collisionDetector = new CollisionDetector();
    boolean collisionDetected = collisionDetector.detectCollision(bird, game.getPipes());
    assertTrue("Collision should be detected when bird hits top pipe", collisionDetected);
  }

  /**
   * Tests that the game correctly updates score when bird passes a pipe.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Initially score should be 0
    assertEquals(0, game.getScore());
    
    // Simulate passing a pipe (this would normally happen in the game loop)
    // We'll directly call updateScore to test the scoring logic
    game.updateScore(); // This internally calls scoreBoard.updateScore()
    
    // Score should now be 1
    assertEquals(1, game.getScore());
  }
}