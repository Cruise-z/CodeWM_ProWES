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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
    // Create a new game instance
    Game game = new Game();
    
    // Verify that game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.bird);
    assertNotNull(game.pipe);
    assertNotNull(game.collisionDetector);
    assertNotNull(game.scoreBoard);
    
    // Note: We cannot fully test startGame() here due to the infinite loop,
    // but we can verify the basic setup works.
  }

  /**
   * Tests a small core rule: collision detection between bird and pipe.
   * This ensures that the collision logic works as expected.
   */
  @Test
  public void testCollisionDetectionRule() {
    // Create game components
    Bird bird = new Bird();
    Pipe pipe = new Pipe();
    CollisionDetector collisionDetector = new CollisionDetector();
    
    // Test case 1: No collision - bird above top pipe
    bird = new Bird(); // Reset bird position
    pipe = new Pipe(); // Reset pipe position
    assertFalse(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 2: Collision - bird hits top pipe
    bird = new Bird(); // Reset bird position
    bird.yPosition = 100; // Place bird above top pipe
    pipe = new Pipe(); // Reset pipe position
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 3: Collision - bird hits bottom pipe
    bird = new Bird(); // Reset bird position
    bird.yPosition = 300; // Place bird below top pipe but above bottom pipe
    pipe = new Pipe(); // Reset pipe position
    assertTrue(collisionDetector.detectCollision(bird, pipe));
    
    // Test case 4: Collision - bird hits ground
    bird = new Bird(); // Reset bird position
    bird.yPosition = 500; // Place bird at ground level
    pipe = new Pipe(); // Reset pipe position
    assertTrue(collisionDetector.detectCollision(bird, pipe));
  }

  /**
   * Tests score update functionality.
   * Ensures that score is correctly incremented when bird passes a pipe.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create game components
    ScoreBoard scoreBoard = new ScoreBoard();
    Pipe pipe = new Pipe();
    
    // Verify initial score
    assertEquals(0, scoreBoard.getScore());
    
    // Update score once
    scoreBoard.updateScore();
    assertEquals(1, scoreBoard.getScore());
    
    // Update score again
    scoreBoard.updateScore();
    assertEquals(2, scoreBoard.getScore());
  }
}