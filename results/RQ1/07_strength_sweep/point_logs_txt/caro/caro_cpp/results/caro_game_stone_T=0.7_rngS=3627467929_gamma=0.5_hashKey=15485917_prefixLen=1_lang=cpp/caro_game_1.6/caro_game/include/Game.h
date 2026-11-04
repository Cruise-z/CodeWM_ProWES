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
#include <array>

class Game {
 public:
  // Constructor initializes the game state
  Game();

  // Starts the game by initializing players and rules
  void start_game();

  // Ends the game and cleans up resources
  void end_game();

 private:
  // Players in the game
  Player player1_;
  Player player2_;

  // Rules engine for checking game status
  Rules rules_;

  // Game board represented as array of integers
  // 0 = empty, 1 = player1 mark, 2 = player2 mark
  std::array<int, 9> board_;
};

#endif  // INCLUDE_GAME_H_