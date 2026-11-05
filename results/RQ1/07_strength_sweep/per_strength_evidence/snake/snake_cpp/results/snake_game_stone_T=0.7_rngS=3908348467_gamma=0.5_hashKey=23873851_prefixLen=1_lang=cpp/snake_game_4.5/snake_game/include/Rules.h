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

namespace snake_game {

/// @brief Implements game rules and state transitions for the Snake game.
class Rules {
 public:
  /// @brief Checks if the snake has collided with itself or the map boundaries.
  /// @param snake The snake entity to check.
  /// @param map The game map boundaries.
  /// @return True if collision occurred, false otherwise.
  bool CheckCollision(const Snake& snake, const Map& map) const;

  /// @brief Checks if the food has been consumed by the snake.
  /// @param snake The snake entity.
  /// @param food The food entity.
  /// @return True if food is consumed, false otherwise.
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions.
  /// @param snake The snake entity to potentially grow.
  /// @param food The food entity to possibly regenerate.
  /// @param map The game map for boundary checking.
  void UpdateGameState(Snake* snake, Food* food, const Map& map) const;

 private:
  /// @brief Checks if the snake's head collides with any part of its body.
  /// @param snake The snake entity to check.
  /// @return True if self-collision occurred, false otherwise.
  bool CheckSelfCollision(const Snake& snake) const;

  /// @brief Checks if the snake's head is outside the map boundaries.
  /// @param snake The snake entity.
  /// @param map The game map.
  /// @return True if boundary collision occurred, false otherwise.
  bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;
};

}  // namespace snake_game

#endif  // INCLUDE_RULES_H_