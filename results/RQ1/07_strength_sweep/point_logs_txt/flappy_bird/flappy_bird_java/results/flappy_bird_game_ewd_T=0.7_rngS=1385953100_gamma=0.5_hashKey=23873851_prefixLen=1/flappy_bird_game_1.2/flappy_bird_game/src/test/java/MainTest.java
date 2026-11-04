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
    // Create a new game instance
    Game game = new Game();
    
    // Verify game components are properly initialized
    assertNotNull(game.getBird());
    assertNotNull(game.getPipe());
    assertNotNull(game.getCollisionDetector());
    assertNotNull(game.getScoreBoard());
    
    // Verify initial score is zero
    assertEquals(0, game.getScore());
  }

  /**
   * Test the core rule: bird movement physics.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Create a bird at a known position
    Bird bird = new Bird(100, 300, 0.5, -10.0);
    
    // Verify initial state
    assertEquals(100, bird.getXPosition());
    assertEquals(300, bird.getYPosition());
    assertEquals(0.0, bird.getVerticalVelocity(), 0.001);
    
    // Move the bird
    bird.move();
    
    // Verify gravity was applied
    assertEquals(100, bird.getXPosition());
    assertTrue(bird.getYPosition() > 300); // Bird should fall
    assertTrue(bird.getVerticalVelocity() > 0); // Velocity should be positive (falling)
    
    // Make the bird flap
    bird.flap();
    
    // Verify flap worked
    assertEquals(100, bird.getXPosition());
    assertTrue(bird.getYPosition() > 300); // Position might have changed due to previous move
    assertEquals(-10.0, bird.getVerticalVelocity(), 0.001); // Should be set to lift force
  }

  /**
   * Test the core rule: pipe generation and movement.
   */
  @Test
  public void testPipeGenerationAndMovement() {
    // Create a pipe
    Pipe pipe = new Pipe(600, 150, 3, 80, 500);
    
    // Verify initial state
    assertEquals(600, pipe.getXPosition());
    assertTrue(pipe.getTopPipeHeight() > 0);
    assertTrue(pipe.getBottomPipeHeight() > 0);
    assertFalse(pipe.isPassed());
    
    // Move the pipe
    pipe.move();
    
    // Verify movement occurred
    assertEquals(597, pipe.getXPosition()); // Should have moved left by speed
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify new pipe was generated
    assertTrue(pipe.getTopPipeHeight() > 0);
    assertTrue(pipe.getBottomPipeHeight() > 0);
    assertFalse(pipe.isPassed());
  }

  /**
   * Test the core rule: collision detection.
   */
  @Test
  public void testCollisionDetection() {
    // Create a bird and pipe
    Bird bird = new Bird(100, 300, 0.5, -10.0);
    Pipe pipe = new Pipe(120, 150, 3, 80, 500);
    
    // Create collision detector
    CollisionDetector detector = new CollisionDetector();
    
    // Verify no collision initially
    assertFalse(detector.detectCollision(bird, pipe));
    
    // Move bird into collision position
    bird = new Bird(120, 200, 0.5, -10.0); // Position bird to collide with top pipe
    
    // Verify collision detected
    assertTrue(detector.detectCollision(bird, pipe));
  }

  /**
   * Test the core rule: score updates.
   */
  @Test
  public void testScoreUpdates() {
    // Create a scoreboard
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score
    scoreBoard.updateScore();
    
    // Verify score increased
    assertEquals(1, scoreBoard.getScore());
    
    // Reset score
    scoreBoard.resetScore();
    
    // Verify score reset
    assertEquals(0, scoreBoard.getScore());
  }
  
  /**
   * Helper method to check if object is not null.
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}