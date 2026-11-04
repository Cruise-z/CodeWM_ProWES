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

#include <memory>
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/// @brief Main game orchestration class that coordinates all game components
class Game {
 public:
  /// @brief Constructs a new Game instance with default settings
  Game();

  /// @brief Runs the main game loop until termination condition is met
  void Run();

 private:
  /// @brief Snake entity managing the player's snake
  Snake snake_;

  /// @brief Food entity managing food items
  Food food_;

  /// @brief Map entity managing the game board
  Map map_;

  /// @brief Rules entity managing game state and rules
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_