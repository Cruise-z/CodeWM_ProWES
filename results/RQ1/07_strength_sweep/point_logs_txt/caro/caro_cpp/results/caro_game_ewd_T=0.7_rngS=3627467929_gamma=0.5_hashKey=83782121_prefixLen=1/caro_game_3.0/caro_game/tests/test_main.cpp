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
    // Just verify the object can be created and methods can be called
    // without crashing
    game.start_game();
    game.end_game();
  }

  // Test one small core rule - check_win functionality
  {
    Player player1;
    Player player2;
    Rules rules;

    // Simulate a win condition for player1
    // Place marks at positions 0, 1, 2 (a win for first row)
    player1.place_mark(0);
    player1.place_mark(1);
    player1.place_mark(2);

    // Check if player1 has won
    bool player1_won = rules.check_win(player1.get_marks(), player2.get_marks());
    
    assert(player1_won == true);
    
    std::cout << "Test passed: Player1 wins with marks at positions 0, 1, 2" << std::endl;
  }
  
  std::cout << "All tests passed!" << std::endl;
  return 0;
}