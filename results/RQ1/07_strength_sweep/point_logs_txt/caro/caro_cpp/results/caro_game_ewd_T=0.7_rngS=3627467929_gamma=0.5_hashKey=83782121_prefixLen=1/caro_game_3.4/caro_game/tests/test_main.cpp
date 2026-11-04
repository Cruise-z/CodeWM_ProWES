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

  // Test one small core rule
  {
    Player player1;
    Player player2;
    Rules rules;
    
    // Test that players can place marks
    player1.place_mark(0);
    player2.place_mark(1);
    
    // Test initial state - no win
    assert(!rules.check_win());
    
    // Test win condition for first player (simple case)
    player1.place_mark(3);
    player1.place_mark(6);
    
    // This should not result in a win yet (need 3 in a row)
    assert(!rules.check_win());
    
    std::cout << "All tests passed!" << std::endl;
  }
  
  return 0;
}