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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Just verify that we can create a game instance
    Game game = new Game();
    assertTrue("Game should be instantiated successfully", game != null);
  }

  /**
   * Tests the collision detection rule with a simple scenario.
   * Verifies that collision is detected when bird hits the ground.
   */
  @Test
  public void testCollisionDetectionGround() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100);
    CollisionDetector collisionDetector = new CollisionDetector();

    // Position bird at ground level to trigger collision
    bird.setY(480); // Bird height is 30, ground is at 480 (500 - 20)

    // Verify collision is detected
    assertTrue("Collision should be detected when bird hits the ground",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests that the score board correctly increments the score.
   */
  @Test
  public void testScoreBoardUpdate() {
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Initial score should be 0
    assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    
    // Update score
    int newScore = scoreBoard.updateScore();
    
    // Score should now be 1
    assertEquals("Score should increment by 1", 1, newScore);
    assertEquals("Score should be 1 after update", 1, scoreBoard.getScore());
  }

  /**
   * Tests that the bird's movement updates its position correctly.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Store initial position
    double initialY = bird.getY();
    double initialVelocity = bird.getVelocity();
    
    // Move bird
    bird.move();
    
    // Verify position changed due to gravity
    assertTrue("Bird Y position should increase due to gravity",
        bird.getY() > initialY);
    assertTrue("Bird velocity should increase due to gravity",
        bird.getVelocity() > initialVelocity);
  }

  /**
   * Tests that the pipe generates with valid heights.
   */
  @Test
  public void testPipeGeneration() {
    Pipe pipe = new Pipe(100);
    
    // Check that pipe heights are within valid ranges
    double topHeight = pipe.getTopHeight();
    double bottomHeight = pipe.getBottomHeight();
    
    assertTrue("Top pipe height should be >= minimum", topHeight >= 50);
    assertTrue("Top pipe height should be <= maximum", topHeight <= 350);
    assertTrue("Bottom pipe height should be positive", bottomHeight > 0);
    
    // Verify pipe gap is correct
    assertEquals("Pipe gap should be 150", 150, pipe.getGap());
  }
}