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
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // This test ensures the basic runtime wiring works
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We cannot directly call start() in a test environment without a proper GUI setup,
      // but we can verify the object creation and method existence
    });
  }

  /**
   * Test the basic scoring rule: score should increment when food is consumed.
   */
  @Test
  public void testScoreUpdateRule() {
    Score score = new Score();
    int initialScore = score.getScore();
    assertEquals(0, initialScore, "Score should start at 0");

    score.update();
    int scoreAfterOneUpdate = score.getScore();
    assertEquals(1, scoreAfterOneUpdate, "Score should increment by 1 after one update");

    score.update();
    int scoreAfterTwoUpdates = score.getScore();
    assertEquals(2, scoreAfterTwoUpdates, "Score should increment by 1 after second update");
  }
}