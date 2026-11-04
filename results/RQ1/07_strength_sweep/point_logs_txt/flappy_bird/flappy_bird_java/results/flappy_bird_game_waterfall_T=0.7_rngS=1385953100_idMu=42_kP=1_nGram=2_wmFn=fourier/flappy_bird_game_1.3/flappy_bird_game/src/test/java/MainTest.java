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
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test mainly verifies that the Game class can be instantiated
    // and that the basic structure works without throwing exceptions
    Game game = new Game();
    assertNotNull(game);
  }

  /**
   * Tests the basic collision detection logic with a simple case.
   * Verifies that collision is properly detected when bird hits a pipe.
   */
  @Test
  public void testSimpleCollisionDetection() {
    // Create a game instance to access collision detection
    Game game = new Game();
    
    // Access the collision detector directly for testing
    CollisionDetector detector = new CollisionDetector();
    
    // Create a bird at a position that should collide with a pipe
    Bird bird = new Bird();
    bird.flap(); // Make sure bird has some velocity
    
    // Create a pipe that will cause collision
    Pipe pipe = new Pipe(0.0); // Position the pipe at x=0
    pipe.generate(); // Generate pipe with random height
    
    // Manually set pipe positions to ensure collision
    pipe = new Pipe(0.0);
    pipe.setPassedBird(false);
    // Set pipe heights to create a collision scenario
    pipe.getClass().getDeclaredField("topPipeHeight").setAccessible(true);
    pipe.getClass().getDeclaredField("topPipeY").setAccessible(true);
    pipe.getClass().getDeclaredField("bottomPipeY").setAccessible(true);
    pipe.getClass().getDeclaredField("bottomPipeHeight").setAccessible(true);
    pipe.getClass().getDeclaredField("topPipeHeight").set(pipe, 100);
    pipe.getClass().getDeclaredField("topPipeY").set(pipe, 0);
    pipe.getClass().getDeclaredField("bottomPipeY").set(pipe, 250);
    pipe.getClass().getDeclaredField("bottomPipeHeight").set(pipe, 150);
    
    // Place bird in a position where it should collide with the top pipe
    bird = new Bird();
    bird.getClass().getDeclaredField("yPosition").setAccessible(true);
    bird.getClass().getDeclaredField("velocity").setAccessible(true);
    bird.getClass().getDeclaredField("yPosition").set(bird, 50.0);
    bird.getClass().getDeclaredField("velocity").set(bird, 0.0);
    
    // Test collision detection
    Pipe[] pipes = {pipe};
    boolean collisionDetected = detector.detectCollision(bird, pipes);
    assertTrue("Collision should be detected when bird hits top pipe", collisionDetected);
  }

  /**
   * Tests that the score board correctly increments when a pipe is passed.
   */
  @Test
  public void testScoreUpdate() {
    // Create a score board instance
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create a pipe that has not been passed yet
    Pipe pipe = new Pipe(0.0);
    pipe.setPassedBird(false);
    
    // Manually adjust pipe position to simulate passing
    pipe.getClass().getDeclaredField("xPosition").setAccessible(true);
    pipe.getClass().getDeclaredField("xPosition").set(pipe, -50.0);
    
    // Create a pipe array and add the pipe
    Pipe[] pipes = {pipe};
    
    // Update score
    scoreBoard.updateScore(pipes);
    
    // Verify score increased by 1
    assertEquals("Score should be incremented by 1 after passing a pipe", 1, scoreBoard.getScore());
  }

  /**
   * Tests that the bird's movement logic works as expected.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Store initial position
    double initialY = bird.getYPosition();
    double initialVelocity = bird.getVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify position changed due to gravity
    assertTrue("Bird's Y position should change after moving", bird.getYPosition() > initialY);
    assertTrue("Bird's velocity should increase due to gravity", bird.getVelocity() > initialVelocity);
  }

  /**
   * Tests that the pipe generation creates valid pipe configurations.
   */
  @Test
  public void testPipeGeneration() {
    Pipe pipe = new Pipe(400.0);
    pipe.generate();
    
    // Verify pipe properties are within expected ranges
    assertTrue("Top pipe height should be within valid range", 
        pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 350);
    assertTrue("Bottom pipe height should be positive", pipe.getBottomPipeHeight() > 0);
    assertTrue("Pipe width should be constant", pipe.getPipeWidth() == 50);
    assertFalse("Pipe should initially not be marked as passed", pipe.isPassedBird());
  }

  /**
   * Helper method to check if an object is not null.
   * This is a workaround since JUnit 4 doesn't have assertNotnull.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}