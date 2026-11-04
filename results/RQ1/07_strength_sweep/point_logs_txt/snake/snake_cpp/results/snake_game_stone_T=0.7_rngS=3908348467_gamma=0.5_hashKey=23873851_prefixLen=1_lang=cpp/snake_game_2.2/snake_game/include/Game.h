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

/// @brief Orchestrates the game lifecycle by managing the snake, food, map, and rules.
class Game {
 public:
  /// @brief Constructs a new Game instance with default map size (10x10).
  Game();

  /// @brief Constructs a new Game instance with specified map dimensions.
  /// @param width The width of the game map.
  /// @param height The height of the game map.
  Game(int width, int height);

  /// @brief Runs the main game loop until the game ends.
  void run();

 private:
  /// @brief The snake in the game.
  Snake snake_;

  /// @brief The food item in the game.
  Food food_;

  /// @brief The game map.
  Map map_;

  /// @brief The game rules engine.
  Rules rules_;
};

}  // namespace snake_game

#endif  // INCLUDE_GAME_H_