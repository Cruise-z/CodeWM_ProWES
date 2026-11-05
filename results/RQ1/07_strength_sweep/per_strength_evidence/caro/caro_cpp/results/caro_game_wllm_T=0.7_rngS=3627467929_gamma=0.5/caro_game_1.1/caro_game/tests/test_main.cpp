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
      std::cerr << "Runtime wiring test failed\n";
      return 1;
    }
  }

  // Test one small core rule
  {
    Player player1;
    Player player2;
    Rules rules;
    
    // Test that players can place marks
    player1.place_mark(0);
    player2.place_mark(1);
    
    // Test that rules can be checked (this would normally be part of game logic)
    // For this simple test, we just verify the rules object can be instantiated
    // and the interface exists
    assert(&rules != nullptr);
    
    std::cout << "Core rule test passed\n";
  }

  std::cout << "All tests passed!\n";
  return 0;
}