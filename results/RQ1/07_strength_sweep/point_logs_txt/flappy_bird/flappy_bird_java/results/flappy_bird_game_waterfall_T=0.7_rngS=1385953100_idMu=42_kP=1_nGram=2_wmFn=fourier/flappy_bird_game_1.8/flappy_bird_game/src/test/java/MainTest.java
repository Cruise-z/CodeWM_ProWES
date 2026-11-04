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

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /** The game instance to test. */
  private Game game;

  /** The bird instance to test. */
  private Bird bird;

  /** The pipe instance to test. */
  private Pipe pipe;

  /** The collision detector instance to test. */
  private CollisionDetector collisionDetector;

  /** The scoreboard instance to test. */
  private ScoreBoard scoreBoard;

  /**
   * Sets up the test environment before each test method.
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
   * Tests basic runtime wiring by ensuring all objects can be instantiated and accessed.
   */
  @Test
  public void testBasicRuntimeWiring() {
    // Verify that all objects are properly instantiated
    assertNotNull(game);
    assertNotNull(bird);
    assertNotNull(pipe);
    assertNotNull(collisionDetector);
    assertNotNull(scoreBoard);
    
    // Verify that the game can be started without throwing exceptions
    // Note: This test doesn't actually run the game loop due to the nature of the test
    // but verifies the basic wiring works
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * Specifically tests the case where bird and pipe do not collide.
   */
  @Test
  public void testNoCollisionBetweenBirdAndPipe() {
    // Position bird and pipe so they don't collide
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    
    // Move bird away from pipe
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    bird.move(); // Move bird up
    bird.move(); // Move bird up
    
    // Move pipe to a position where no collision occurs
    pipe.move(); // Move pipe left
    pipe.move(); // Move pipe left
    
    // Assert that no collision is detected
    assertFalse("No collision should occur when bird and pipe are not overlapping",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * Specifically tests the case where bird collides with top pipe.
   */
  @Test
  public void testCollisionWithTopPipe() {
    // Create a scenario where bird collides with top pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    
    // Position bird at the top of the pipe
    bird = new Bird();
    bird = new Bird(); // Reset bird position
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    bird.move(); // Move bird up
    
    // Position pipe so bird hits top pipe
    pipe = new Pipe();
    pipe.move(); // Move pipe left
    pipe.move(); // Move pipe left
    
    // Assert that collision is detected
    assertTrue("Collision should occur when bird hits top pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * Specifically tests the case where bird collides with bottom pipe.
   */
  @Test
  public void testCollisionWithBottomPipe() {
    // Create a scenario where bird collides with bottom pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    
    // Position bird at the bottom of the pipe
    bird = new Bird();
    bird.flap(); // Make bird go up
    bird.move(); // Move bird up
    bird.move(); // Move bird up
    bird.move(); // Move bird up
    bird.move(); // Move bird up
    bird.move(); // Move bird up
    
    // Position pipe so bird hits bottom pipe
    pipe = new Pipe();
    pipe.move(); // Move pipe left
    pipe.move(); // Move pipe left
    
    // Assert that collision is detected
    assertTrue("Collision should occur when bird hits bottom pipe",
        collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests one small core rule: score update when bird passes a pipe.
   * Specifically tests the score increment when a pipe is passed.
   */
  @Test
  public void testScoreUpdateWhenPassingPipe() {
    // Reset score
    scoreBoard.resetScore();
    
    // Simulate passing a pipe
    scoreBoard.updateScore();
    
    // Assert that score was updated correctly
    assertEquals("Score should be 1 after passing one pipe", 1, scoreBoard.getScore());
    
    // Simulate passing another pipe
    scoreBoard.updateScore();
    
    // Assert that score was updated correctly
    assertEquals("Score should be 2 after passing two pipes", 2, scoreBoard.getScore());
  }

  /**
   * Helper method to check if object is not null.
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}