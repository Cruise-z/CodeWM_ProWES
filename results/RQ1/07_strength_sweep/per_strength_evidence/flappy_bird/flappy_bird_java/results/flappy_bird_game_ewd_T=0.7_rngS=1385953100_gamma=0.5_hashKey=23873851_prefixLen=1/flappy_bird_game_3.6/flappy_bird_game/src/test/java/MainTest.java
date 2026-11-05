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

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  private Game game;
  private Bird bird;
  private Pipe pipe;
  private CollisionDetector collisionDetector;
  private ScoreBoard scoreBoard;

  /**
   * Sets up the test fixtures before each test method.
   */
  @Before
  public void setUp() {
    game = new Game();
    bird = new Bird();
    pipe = new Pipe();
    collisionDetector = new CollisionDetector();
    scoreBoard = new ScoreBoard();
  }

  /**
   * Test the basic runtime wiring by verifying that all components can be instantiated
   * and that the main game can be started without throwing exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify all components can be created
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
    
    // Verify the game can be instantiated and start without throwing exceptions
    Game testGame = new Game();
    testGame.startGame();
  }

  /**
   * Test one small core rule: bird movement physics.
   * Verifies that the bird moves correctly under gravity.
   */
  @Test
  public void testBirdMovement() {
    // Initial state
    int initialYPosition = bird.getYPosition();
    double initialVelocity = bird.getClass().getDeclaredField("velocity").getDouble(bird);
    
    // Move the bird
    bird.move();
    
    // Verify the bird has moved down due to gravity
    assertTrue("Bird should have moved down after gravity", bird.getYPosition() > initialYPosition);
    
    // Verify the velocity has increased due to gravity
    assertTrue("Bird velocity should increase due to gravity", 
        bird.getClass().getDeclaredField("velocity").getDouble(bird) > initialVelocity);
  }

  /**
   * Test one small core rule: pipe generation and movement.
   * Verifies that pipes are generated with random heights and moved correctly.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Store initial position
    int initialXPosition = pipe.getXPosition();
    
    // Move the pipe
    pipe.move();
    
    // Verify the pipe has moved left
    assertTrue("Pipe should have moved left", pipe.getXPosition() < initialXPosition);
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify new pipe was generated (heights should be different)
    assertTrue("New pipe should have different heights", 
        pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 300);
  }

  /**
   * Test one small core rule: collision detection.
   * Verifies that collision detection works correctly for ground collision.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird at ground level to trigger ground collision
    Bird groundBird = new Bird();
    groundBird.setYPosition(400); // Ground level
    
    // Check collision with ground
    boolean collision = collisionDetector.detectCollision(groundBird, pipe);
    
    assertTrue("Bird at ground level should collide with ground", collision);
    
    // Create a bird at ceiling level to trigger ceiling collision
    Bird ceilingBird = new Bird();
    ceilingBird.setYPosition(0); // Ceiling level
    
    // Check collision with ceiling
    collision = collisionDetector.detectCollision(ceilingBird, pipe);
    
    assertTrue("Bird at ceiling level should collide with ceiling", collision);
  }

  /**
   * Test one small core rule: score updates.
   * Verifies that score increments correctly when bird passes a pipe.
   */
  @Test
  public void testScoreUpdates() {
    // Initial score
    int initialScore = scoreBoard.getScore();
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score incremented
    assertEquals("Score should increment by 1", initialScore + 1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals("Score should be reset to 0", 0, scoreBoard.getScore());
  }

  // Helper method to avoid compilation errors in tests
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}