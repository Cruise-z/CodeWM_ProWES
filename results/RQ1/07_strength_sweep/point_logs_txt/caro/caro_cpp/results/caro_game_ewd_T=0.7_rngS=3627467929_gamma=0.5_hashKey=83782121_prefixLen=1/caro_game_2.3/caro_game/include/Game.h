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

#ifndef INCLUDE_GAME_H_
#define INCLUDE_GAME_H_

#include "Player.h"
#include "Rules.h"
#include <vector>

class Game {
 public:
  // Constructor initializes players and rules
  Game();

  // Starts the game by initializing the board and starting the game loop
  void start_game();

  // Ends the game by cleaning up resources and displaying final results
  void end_game();

 private:
  // Players in the game
  Player player1_;
  Player player2_;

  // Rules for the game
  Rules rules_;

  // Board state represented as a 3x3 grid
  std::vector<std::vector<int>> board_;
};

#endif  // INCLUDE_GAME_H_