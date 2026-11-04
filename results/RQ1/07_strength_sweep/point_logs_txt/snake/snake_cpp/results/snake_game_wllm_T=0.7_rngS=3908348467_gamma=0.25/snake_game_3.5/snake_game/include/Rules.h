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

/// @brief Rules class containing game logic and state transition rules
class Rules {
 public:
  /// @brief Check if the snake has collided with the map boundaries or itself
  /// @param head_position The current head position of the snake
  /// @param map The game map to check against
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const Position& head_position, const Map& map) const;

  /// @brief Check if the snake has consumed food
  /// @param snake_head The current head position of the snake
  /// @param food The food item to check against
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const Position& snake_head, const Food& food) const;

  /// @brief Update the game state based on current conditions
  /// @param snake Reference to the snake object to update
  /// @param food Reference to the food object to update
  /// @param map Reference to the map object to validate against
  void UpdateGameState(Snake& snake, Food& food, const Map& map) const;
};

#endif  // INCLUDE_RULES_H_