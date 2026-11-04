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

  // Test one small core rule: player placing a mark
  {
    Player player;
    // Place a mark at position 0
    player.place_mark(0);
    
    // Verify the player's internal state (this would need to be exposed 
    // through a getter method if we wanted to test it properly)
    // For now, just ensure no crash occurs when calling place_mark
  }

  std::cout << "All tests passed!" << std::endl;
  return 0;
}