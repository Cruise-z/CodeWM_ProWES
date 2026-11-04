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

/// @brief Game rules engine that handles state transitions and collision detection
class Rules {
 public:
  /// @brief Constructs a new Rules instance with the specified game map
  /// @param map The game map used for boundary checks and collision detection
  explicit Rules(const Map& map);

  /// @brief Checks if the snake has collided with the map boundary or itself
  /// @param snake The snake to check for collisions
  /// @return True if a collision occurred, false otherwise
  bool CheckCollision(const Snake& snake) const;

  /// @brief Checks if the snake has consumed the food
  /// @param snake The snake that might have consumed the food
  /// @param food The food item to check
  /// @return True if the snake's head is at the same position as the food
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake whose state may change
  /// @param food Reference to the food that may be consumed
  /// @param game_over Reference to a boolean indicating if the game is over
  void UpdateGameState(Snake& snake, Food& food, bool& game_over) const;

 private:
  /// @brief The game map used for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_