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

/// @brief Game rules and state transition logic
class Rules {
 public:
  /// @brief Check if a position collides with map boundaries or snake body
  /// @param position The position to check
  /// @param map The game map
  /// @param snake The snake entity
  /// @return True if collision occurs, false otherwise
  bool CheckCollision(const Position& position, const Map& map, const Snake& snake) const;

  /// @brief Check if food is consumed at the snake's head position
  /// @param snake_head The current head position of the snake
  /// @param food The food item
  /// @return True if food is consumed, false otherwise
  bool CheckFoodConsumption(const Position& snake_head, const Food& food) const;

  /// @brief Update game state based on current conditions
  /// @param snake Reference to the snake entity
  /// @param food Reference to the food item
  /// @param map Reference to the game map
  void UpdateGameState(Snake& snake, Food& food, const Map& map) const;

 private:
  /// @brief Helper method to check boundary collision
  /// @param position The position to check
  /// @param map The game map
  /// @return True if position is outside map boundaries, false otherwise
  bool IsBoundaryCollision(const Position& position, const Map& map) const;

  /// @brief Helper method to check self-collision
  /// @param position The position to check
  /// @param snake The snake entity
  /// @return True if position collides with snake body, false otherwise
  bool IsSelfCollision(const Position& position, const Snake& snake) const;
};

#endif  // INCLUDE_RULES_H_