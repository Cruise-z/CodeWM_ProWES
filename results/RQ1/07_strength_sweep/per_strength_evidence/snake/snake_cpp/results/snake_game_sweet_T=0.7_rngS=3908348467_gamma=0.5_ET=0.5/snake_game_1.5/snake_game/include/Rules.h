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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <vector>

/// @brief Game rules engine class that handles state transitions and game logic
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with the boundaries or itself
  /// @param snake The snake entity to check
  /// @param map The game map boundaries
  /// @return True if collision detected, false otherwise
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake The snake entity
  /// @param food The food item
  /// @return True if food consumed, false otherwise
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake entity
  /// @param food The food item
  /// @param map The game map
  /// @return True if game should continue, false if game over
  bool UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Maximum number of moves before game over (for safety)
  static constexpr int kMaxMoves = 10000;
  
  /// @brief Counter for total moves made in the game
  int move_count_;
};

#endif  // INCLUDE_RULES_H_