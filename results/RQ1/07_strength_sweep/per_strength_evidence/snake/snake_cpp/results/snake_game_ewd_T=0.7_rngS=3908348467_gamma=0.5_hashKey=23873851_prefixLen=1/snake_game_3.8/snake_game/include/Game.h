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

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

namespace snake_game {

/// @brief Main game orchestration class
class Game {
 public:
  /// @brief Construct a new Game object
  Game();

  /// @brief Run the main game loop
  void run();

 private:
  /// @brief Snake entity in the game
  Snake snake_;

  /// @brief Food item in the game
  Food food_;

  /// @brief Game map with boundaries
  Map map_;

  /// @brief Game rules engine
  Rules rules_;
};

}  // namespace snake_game

#endif  // INCLUDE_GAME_H_