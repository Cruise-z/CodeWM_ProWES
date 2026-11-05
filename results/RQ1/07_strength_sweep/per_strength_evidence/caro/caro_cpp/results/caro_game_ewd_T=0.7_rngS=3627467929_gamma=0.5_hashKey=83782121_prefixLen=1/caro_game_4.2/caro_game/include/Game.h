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
  // Constructor initializes players and rules
  Game();

  // Destructor
  ~Game() = default;

  // Deleted copy constructor and assignment operator to prevent copying
  Game(const Game&) = delete;
  Game& operator=(const Game&) = delete;

  // Starts the game by initializing players and rules
  void start_game();

  // Ends the game
  void end_game();

 private:
  // Player instances
  Player player1_;
  Player player2_;

  // Rules instance
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_