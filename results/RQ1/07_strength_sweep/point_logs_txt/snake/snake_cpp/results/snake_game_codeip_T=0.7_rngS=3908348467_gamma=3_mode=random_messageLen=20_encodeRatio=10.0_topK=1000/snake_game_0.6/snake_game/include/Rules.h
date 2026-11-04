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
  /// @brief Constructs a new Rules instance
  /// @param map Reference to the game map
  explicit Rules(const Map& map);

  /// @brief Checks if the snake has collided with itself or the boundaries
  /// @param snake Reference to the snake entity
  /// @return True if collision occurred, false otherwise
  bool checkCollision(const Snake& snake) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake Reference to the snake entity
  /// @param food Reference to the food entity
  /// @return True if food was consumed, false otherwise
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake entity
  /// @param food Reference to the food entity
  /// @param map Reference to the game map
  void updateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Reference to the game map
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_