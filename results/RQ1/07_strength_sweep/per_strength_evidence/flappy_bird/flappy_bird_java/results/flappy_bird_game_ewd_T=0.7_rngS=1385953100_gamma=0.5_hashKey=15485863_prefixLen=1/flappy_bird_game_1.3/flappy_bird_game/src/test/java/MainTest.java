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
    assertTrue("Game should be running after start", game.isRunning());
  }

  /**
   * Test the core rule: bird movement physics.
   * Verifies that the bird moves correctly with gravity applied.
   */
  @Test
  public void testBirdMovementPhysics() {
    // Given: A new bird instance
    Bird bird = new Bird();
    
    // When: The bird moves multiple times
    bird.move();
    bird.move();
    bird.move();
    
    // Then: The bird's position should reflect gravity
    assertEquals("Bird y position should be affected by gravity", 253, bird.getYPosition());
    assertEquals("Bird velocity should increase due to gravity", 3, bird.getVelocity());
  }

  /**
   * Test the core rule: pipe generation with random heights.
   * Verifies that pipes are generated with valid dimensions.
   */
  @Test
  public void testPipeGeneration() {
    // Given: A new pipe instance
    Pipe pipe = new Pipe();
    
    // When: The pipe is generated
    pipe.generate();
    
    // Then: The pipe should have valid dimensions
    assertTrue("Top pipe height should be within valid range", 
        pipe.getTopPipeHeight() >= 50 && pipe.getTopPipeHeight() <= 350);
    assertTrue("Bottom pipe height should be positive", 
        pipe.getBottomPipeHeight() > 0);
    assertTrue("Total pipe height should be less than screen height", 
        pipe.getTopPipeHeight() + pipe.getBottomPipeHeight() + pipe.getGapSize() <= 600);
  }

  /**
   * Test the core rule: collision detection between bird and pipe.
   * Verifies that collision is properly detected.
   */
  @Test
  public void testCollisionDetection() {
    // Given: A bird and a pipe at known positions
    Bird bird = new Bird();
    Pipe pipe = new Pipe(100, 150, 3, 200, 200);
    
    // Move bird to a position where collision should occur
    bird.move(); // Y position becomes 253
    bird.move();
    bird.move();
    
    // When: Collision is checked
    CollisionDetector detector = new CollisionDetector();
    boolean collision = detector.detectCollision(bird, pipe);
    
    // Then: Collision should be detected
    assertTrue("Collision should be detected when bird hits pipe", collision);
  }

  /**
   * Test the core rule: score updates when bird passes pipe.
   * Verifies that score increments correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Given: A new score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // When: Score is updated
    scoreBoard.updateScore();
    
    // Then: Score should increment
    assertEquals("Score should be incremented", 1, scoreBoard.getScore());
  }
}