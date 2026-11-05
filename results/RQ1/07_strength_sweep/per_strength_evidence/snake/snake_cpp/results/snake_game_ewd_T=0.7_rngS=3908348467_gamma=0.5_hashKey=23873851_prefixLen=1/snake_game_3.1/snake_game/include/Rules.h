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
  /// @brief Construct a new Rules object
  Rules();

  /// @brief Check if the snake has collided with the map boundaries or itself
  /// @param snake The snake to check for collisions
  /// @param map The game map boundaries
  /// @return true if collision detected, false otherwise
  bool check_collision(const Snake& snake, const Map& map) const;

  /// @brief Check if the snake has consumed the food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return true if food is consumed, false otherwise
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /// @brief Update the game state based on current conditions
  /// @param snake Reference to the snake to update
  /// @param food Reference to the food to update
  /// @param map Reference to the map for boundary checking
  void update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Check if snake collides with itself
  /// @param snake The snake to check
  /// @return true if self-collision detected, false otherwise
  bool check_self_collision(const Snake& snake) const;
};

#endif  // INCLUDE_RULES_H_