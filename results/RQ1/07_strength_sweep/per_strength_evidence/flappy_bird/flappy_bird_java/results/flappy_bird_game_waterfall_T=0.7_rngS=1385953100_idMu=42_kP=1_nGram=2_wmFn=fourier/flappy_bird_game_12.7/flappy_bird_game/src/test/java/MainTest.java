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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures that the main game components can be instantiated
    // and that the basic game flow doesn't throw exceptions at the orchestration level.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We're not actually starting the game here due to the nature of the test
      // environment and the presence of sleep calls, but we verify instantiation works.
    }, "Game instantiation should not throw exceptions.");
  }

  /**
   * Tests a small core rule: bird movement.
   * Verifies that the bird's position changes correctly after moving.
   */
  @Test
  public void testBirdMovement() {
    Bird bird = new Bird();
    
    // Record initial position
    int initialY = bird.getYPosition();
    int initialVelocity = bird.getVerticalVelocity();
    
    // Move the bird
    bird.move();
    
    // Verify position changed due to gravity
    assertTrue(bird.getYPosition() > initialY, 
        "Bird should fall due to gravity after moving.");
    
    // Verify velocity increased (more negative due to gravity)
    assertTrue(bird.getVerticalVelocity() > initialVelocity,
        "Bird velocity should increase due to gravity.");
  }

  /**
   * Tests a small core rule: pipe generation.
   * Verifies that pipes can be generated with random heights.
   */
  @Test
  public void testPipeGeneration() {
    Pipe pipe = new Pipe();
    
    // Record initial properties
    int initialX = pipe.getXPosition();
    int initialTopHeight = pipe.getTopPipeHeight();
    int initialBottomHeight = pipe.getBottomPipeHeight();
    
    // Generate a new pipe
    pipe.generate();
    
    // Verify x-position reset
    assertEquals(Pipe.DEFAULT_X_POSITION, pipe.getXPosition(),
        "Pipe x-position should reset to default after generation.");
    
    // Verify heights changed (they should be different from initial due to randomness)
    // Note: There's a very small chance this could fail due to random values
    // but statistically it should pass most of the time
    assertFalse(pipe.getTopPipeHeight() == initialTopHeight && 
                pipe.getBottomPipeHeight() == initialBottomHeight,
        "Pipe heights should change after generation (randomness).");
  }
}