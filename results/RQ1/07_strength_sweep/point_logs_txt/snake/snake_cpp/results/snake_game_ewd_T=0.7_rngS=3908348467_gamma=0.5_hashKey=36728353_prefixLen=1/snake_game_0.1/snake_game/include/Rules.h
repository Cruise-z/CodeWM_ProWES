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

/// @brief Game rules engine class
class Rules {
 public:
  /// @brief Construct a new Rules object
  /// @param map Game map to apply rules on
  explicit Rules(const Map& map);

  /// @brief Check if snake collides with itself or boundaries
  /// @param snake Snake to check collision for
  /// @return True if collision occurs, false otherwise
  bool checkCollision(const Snake& snake) const;

  /// @brief Check if snake has consumed food
  /// @param snake Snake to check
  /// @param food Food to check
  /// @return True if food is consumed, false otherwise
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Update game state based on current conditions
  /// @param snake Snake to update
  /// @param food Food to update
  void updateGameState(Snake& snake, Food& food) const;

 private:
  /// @brief Reference to the game map
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_