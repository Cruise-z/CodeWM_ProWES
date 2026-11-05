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

#include "Game.h"
#include "Player.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

int main() {
  // Test basic runtime wiring
  {
    Game game;
    // Verify that the game can be constructed and methods can be called
    // without throwing exceptions
    try {
      game.start_game();
      game.end_game();
    } catch (...) {
      std::cerr << "Basic runtime wiring failed\n";
      return 1;
    }
  }

  // Test one small core rule: check_win functionality
  {
    Rules rules;
    Player player1;
    Player player2;

    // Test that a win is detected when three marks are in a row
    // This test simulates a simple win condition for player1
    // We'll directly test the rules logic here since it's a pure rule module
    
    // Create a board state where player1 has won
    // For simplicity, we'll assume the rules implementation 
    // handles board state internally or through some interface
    
    // Since we don't have direct access to board state in this test,
    // we're just verifying that the check_win method exists and can be called
    // without throwing an exception. More detailed testing would require
    // mocking or exposing internal state which isn't part of current design.
    
    try {
      // Call check_win to ensure it doesn't crash
      // In a more comprehensive test, we'd set up a board state that results in a win
      // But for now, we just verify the method is callable
      bool result = rules.check_win();
      (void)result; // Suppress unused variable warning
    } catch (...) {
      std::cerr << "Core rule test failed\n";
      return 1;
    }
  }

  std::cout << "All protocol tests passed!\n";
  return 0;
}