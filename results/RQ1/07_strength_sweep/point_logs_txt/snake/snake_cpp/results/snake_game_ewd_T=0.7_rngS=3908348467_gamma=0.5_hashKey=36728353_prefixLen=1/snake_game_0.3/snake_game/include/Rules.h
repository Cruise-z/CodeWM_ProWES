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
  /// @brief Construct a new Rules object
  /// @param map Game map used for boundary checks
  explicit Rules(const Map& map);

  /// @brief Check if the snake collides with itself or boundaries
  /// @param snake Snake to check for collisions
  /// @return True if collision detected, false otherwise
  bool checkCollision(const Snake& snake) const;

  /// @brief Check if the snake has consumed the food
  /// @param snake Snake that might have eaten the food
  /// @param food Food to check against
  /// @return True if food was consumed, false otherwise
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Update game state after a move
  /// @param snake Snake whose state needs updating
  /// @param food Food whose state might need updating
  void updateGameState(Snake* snake, Food* food) const;

 private:
  /// @brief Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_