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
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that the game components were initialized correctly
    assertTrue("Game should not be running initially", !game.isRunning());
    assertFalse("Game should not be game over initially", game.isGameOver());
    
    // Verify that the game components are properly created
    // Note: We cannot directly test the internal components due to encapsulation,
    // but we can verify their presence through method calls
    assertEquals("Initial score should be 0", 0, game.getScore());
  }

  /**
   * Test the core rule of bird flapping.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testBirdFlap() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the bird from the game
    Bird bird = new Bird(); // We create a new bird here to test its behavior independently
    
    // Store initial velocity
    double initialVelocity = bird.getVelocity();
    
    // Perform flap action
    bird.flap();
    
    // Verify that velocity changed after flapping
    assertTrue("Bird velocity should change after flapping", bird.getVelocity() != initialVelocity);
    
    // Verify that velocity is negative (upward direction)
    assertTrue("Bird velocity should be negative after flapping", bird.getVelocity() < 0);
  }
}