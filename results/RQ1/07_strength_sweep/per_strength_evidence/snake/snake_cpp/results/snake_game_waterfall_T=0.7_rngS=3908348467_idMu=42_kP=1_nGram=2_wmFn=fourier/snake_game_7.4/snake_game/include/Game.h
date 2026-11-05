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

/// @brief Main game orchestrator that coordinates all game components
class Game {
 public:
  /// @brief Construct a new Game object with default map size
  Game();

  /// @brief Construct a new Game object with custom map size
  /// @param width Width of the game map
  /// @param height Height of the game map
  Game(int width, int height);

  /// @brief Run the main game loop
  void Run();

 private:
  /// @brief Game map
  Map map_;

  /// @brief Snake entity
  Snake snake_;

  /// @brief Food entity
  Food food_;

  /// @brief Game rules engine
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_