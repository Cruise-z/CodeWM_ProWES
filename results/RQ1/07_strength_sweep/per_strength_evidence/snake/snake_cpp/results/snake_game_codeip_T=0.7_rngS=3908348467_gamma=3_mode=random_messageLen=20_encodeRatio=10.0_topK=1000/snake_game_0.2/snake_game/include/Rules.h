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

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Game rules and state management
class Rules {
 public:
  /// @brief Constructs a new Rules instance with the specified game map
  /// @param map The game map to apply rules to
  explicit Rules(const Map& map);

  /// @brief Checks if the snake has collided with itself or the map boundaries
  /// @param snake The snake to check for collisions
  /// @return True if collision occurred, false otherwise
  bool checkCollision(const Snake& snake) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake The snake to check
  /// @param food The food to check against
  /// @return True if food was consumed, false otherwise
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake in the game
  /// @param food The food in the game
  /// @return True if game should continue, false if game over
  bool updateGameState(Snake& snake, Food& food) const;

 private:
  /// @brief The game map used for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_