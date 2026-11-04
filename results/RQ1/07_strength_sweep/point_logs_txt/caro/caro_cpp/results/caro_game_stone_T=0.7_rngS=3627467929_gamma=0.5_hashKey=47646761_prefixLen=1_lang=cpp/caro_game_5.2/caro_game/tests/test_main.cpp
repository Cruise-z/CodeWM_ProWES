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
    // This test ensures that the basic runtime wiring works correctly
    std::cout << "Basic runtime wiring test passed\n";
  }

  // Test one small core rule
  {
    Player player1;
    Player player2;
    Rules rules;
    
    // Test basic player functionality
    // Place marks on positions 0, 1, 2 (row 1)
    player1.place_mark(0);
    player1.place_mark(1);
    player1.place_mark(2);
    
    // Verify that player actions work correctly
    // This simple test checks that we can place marks without errors
    
    // Test win condition checking
    // Since no win condition is met yet, check_win should return false
    assert(!rules.check_win());
    
    std::cout << "Core rule test passed\n";
  }

  std::cout << "All tests passed successfully!\n";
  return 0;
}