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

#include <vector>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/// @brief Implements game rules and state transitions
class Rules {
 public:
  /// @brief Construct a new Rules object
  /// @param map The game map used for boundary checks
  explicit Rules(const Map& map);

  /// @brief Check if snake collides with itself or boundaries
  /// @param snake The snake to check
  /// @return True if collision occurs, false otherwise
  bool checkCollision(const Snake& snake) const;

  /// @brief Check if snake has consumed food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return True if food is consumed, false otherwise
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Update game state based on current conditions
  /// @param snake Reference to the snake to potentially grow
  /// @param food Reference to the food to potentially consume
  void updateGameState(Snake& snake, Food& food) const;

 private:
  /// @brief Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_