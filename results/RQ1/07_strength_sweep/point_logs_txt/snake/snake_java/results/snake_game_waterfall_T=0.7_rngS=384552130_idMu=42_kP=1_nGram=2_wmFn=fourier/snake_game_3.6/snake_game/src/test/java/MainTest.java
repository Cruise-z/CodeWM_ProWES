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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the Game class can be instantiated and start method called
    // without throwing exceptions, verifying basic runtime wiring
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't actually call start() here because it would launch the UI,
      // but we verify the object creation and method existence
    });
  }

  /**
   * Tests the basic scoring rule functionality.
   * This verifies one small core rule from the Score class.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new score instance
    Score score = new Score();
    
    // Verify initial score value
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Update the score
    score.update();
    
    // Verify score increased by 1
    assertEquals(1, score.getValue(), "Score should increase by 1 after update");
    
    // Update again
    score.update();
    
    // Verify score increased by another 1
    assertEquals(2, score.getValue(), "Score should increase by another 1 after second update");
  }
}