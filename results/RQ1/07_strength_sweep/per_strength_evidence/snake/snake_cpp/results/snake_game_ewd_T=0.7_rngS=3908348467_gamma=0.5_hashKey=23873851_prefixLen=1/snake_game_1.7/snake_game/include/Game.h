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

/// @brief Main game orchestration class that manages the game lifecycle
class Game {
 public:
  /// @brief Constructs a new Game instance with default settings
  Game();

  /// @brief Runs the main game loop
  void Run();

  /// @brief Gets a pointer to the snake object
  /// @return Pointer to Snake object
  Snake* GetSnake() { return &snake_; }

  /// @brief Gets a pointer to the food object
  /// @return Pointer to Food object
  Food* GetFood() { return &food_; }

  /// @brief Gets a pointer to the map object
  /// @return Pointer to Map object
  Map* GetMap() { return &map_; }

  /// @brief Gets a pointer to the rules object
  /// @return Pointer to Rules object
  Rules* GetRules() { return &rules_; }

 private:
  /// @brief The snake in the game
  Snake snake_;

  /// @brief The food in the game
  Food food_;

  /// @brief The game map
  Map map_;

  /// @brief The game rules
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_