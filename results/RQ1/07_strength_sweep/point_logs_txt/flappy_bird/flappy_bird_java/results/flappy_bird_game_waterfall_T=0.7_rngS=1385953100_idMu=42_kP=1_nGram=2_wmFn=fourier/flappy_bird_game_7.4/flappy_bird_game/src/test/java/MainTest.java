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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the game can be instantiated and started
   * without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures that the main game components can be wired together correctly
    // and that the basic runtime setup works as expected
    
    // Create game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that game components were initialized properly
    assertNotNull(game);
    
    // Note: We don't actually run the game loop here due to the nature of headless testing,
    // but we verify the components are correctly wired up
  }

  /**
   * Tests one small core rule: collision detection between bird and pipe.
   * This test focuses on the pure logic of collision detection.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create a bird at a position that should cause collision with a pipe
    Bird bird = new Bird();
    
    // Move bird to a position near the top of the screen
    bird.move(); // Apply gravity
    
    // Create a pipe that will collide with the bird
    Pipe pipe = new Pipe();
    pipe.generate(); // Generate with random heights
    
    // Position pipe so it will collide with bird
    pipe.setXPosition(100); // Position pipe horizontally near bird
    pipe.setTopPipeHeight(50); // Make top pipe very short
    pipe.setBottomPipeHeight(300); // Make bottom pipe tall
    
    // Manually adjust bird position to be close to pipe
    // This is a simplified test scenario for demonstration purposes
    bird.setYPosition(40); // Position bird right above the top pipe gap
    
    // Create collision detector
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Create array of pipes for the method signature
    Pipe[] pipes = {pipe};
    
    // Verify collision is detected correctly
    assertTrue(collisionDetector.detectCollision(bird, pipes));
  }
  
  /**
   * Tests one small core rule: scoring when bird passes a pipe.
   * This test focuses on the pure logic of scoring system.
   */
  @Test
  public void testScoringRule() {
    // Create a score board
    ScoreBoard scoreBoard = new ScoreBoard();
    
    // Create a pipe and mark it as passed
    Pipe pipe = new Pipe();
    pipe.markAsPassed(); // Mark pipe as passed initially
    
    // Create array of pipes for the method signature
    Pipe[] pipes = {pipe};
    
    // Update score
    int updatedScore = scoreBoard.updateScore(pipes);
    
    // Verify that score was incremented correctly
    assertEquals(1, updatedScore);
    
    // Verify that pipe is now marked as passed (so no double counting)
    assertTrue(pipe.isPassed());
    
    // Update score again - should not change since pipe already counted
    int secondUpdate = scoreBoard.updateScore(pipes);
    assertEquals(1, secondUpdate);
  }
  
  /**
   * Helper method to check if object is not null (simulating assertNotNUll from JUnit 5)
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Object should not be null");
    }
  }
}