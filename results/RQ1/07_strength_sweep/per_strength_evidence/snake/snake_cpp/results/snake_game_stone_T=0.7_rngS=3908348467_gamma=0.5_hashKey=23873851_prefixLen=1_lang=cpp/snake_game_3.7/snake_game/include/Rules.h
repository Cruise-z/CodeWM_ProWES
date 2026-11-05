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
#include <utility>

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Implements game rules and state transitions
class Rules {
 public:
  /// @brief Construct a new Rules object
  Rules();

  /// @brief Check if the snake has collided with the map boundaries or itself
  /// @param snake The snake to check
  /// @param map The game map
  /// @return true if collision occurred, false otherwise
  bool check_collision(const Snake& snake, const Map& map) const;

  /// @brief Check if the snake has consumed the food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return true if food was consumed, false otherwise
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /// @brief Update the game state based on current conditions
  /// @param snake The snake in the game
  /// @param food The food in the game
  /// @param map The game map
  void update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Check if two positions are equal
  /// @param pos1 First position
  /// @param pos2 Second position
  /// @return true if positions are equal, false otherwise
  bool positions_equal(const Position& pos1, const Position& pos2) const;
};

#endif  // INCLUDE_RULES_H_