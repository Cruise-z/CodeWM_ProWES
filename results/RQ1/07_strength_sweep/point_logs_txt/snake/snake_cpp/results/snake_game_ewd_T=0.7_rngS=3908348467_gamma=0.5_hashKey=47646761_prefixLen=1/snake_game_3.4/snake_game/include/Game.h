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

/// @brief Main game orchestration class
class Game {
 public:
  /// @brief Constructs a new Game instance with default dimensions
  Game();

  /// @brief Constructs a new Game instance with specified dimensions
  /// @param width The width of the game map
  /// @param height The height of the game map
  Game(int width, int height);

  /// @brief Runs the main game loop
  void Run();

 private:
  /// @brief The snake entity in the game
  Snake snake_;

  /// @brief The food item in the game
  Food food_;

  /// @brief The game map boundaries
  Map map_;

  /// @brief The game rules engine
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_