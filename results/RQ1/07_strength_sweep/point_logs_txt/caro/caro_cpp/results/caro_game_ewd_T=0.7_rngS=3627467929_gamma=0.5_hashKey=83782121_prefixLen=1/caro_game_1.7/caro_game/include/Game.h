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
#include <memory>

class Game {
 public:
  // Constructor initializes the game state
  Game();

  // Destructor
  ~Game();

  // Starts the game by initializing players and rules
  void start_game();

  // Ends the game and cleans up resources
  void end_game();

 private:
  // Player objects for the two players
  Player player1_;
  Player player2_;

  // Rules object to manage game rules
  Rules rules_;

  // Flag to indicate if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_GAME_H_