/*
 * Copyright 2023 Caro Game Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import main.java.Game;
import main.java.Main;
import main.java.Player;
import main.java.Rules;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main entry point can be invoked without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @org.junit.jupiter.api.Test
  public void testMainEntryCanBeInvoked() {
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests that the Game class can be instantiated and started without throwing exceptions.
   * This verifies basic game orchestration functionality.
   */
  @org.junit.jupiter.api.Test
  public void testGameCanBeStarted() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      game.startGame();
    });
  }

  /**
   * Tests that Player objects can be created and make moves.
   * This verifies basic player action functionality.
   */
  @org.junit.jupiter.api.Test
  public void testPlayerCanMakeMove() {
    Player player = new Player("Test Player");
    assertDoesNotThrow(() -> {
      player.makeMove();
    });
  }

  /**
   * Tests that Rules can validate moves correctly.
   * This verifies one small core rule functionality.
   */
  @org.junit.jupiter.api.Test
  public void testRulesValidateMove() {
    Rules rules = new Rules();
    assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
    assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
    assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
    assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
    assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
    assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
  }
}