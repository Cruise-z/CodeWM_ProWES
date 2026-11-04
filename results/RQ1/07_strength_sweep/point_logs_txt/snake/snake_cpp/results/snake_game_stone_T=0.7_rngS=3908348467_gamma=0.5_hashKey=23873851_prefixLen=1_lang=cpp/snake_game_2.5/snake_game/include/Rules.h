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

/// @brief Contains game rules and state transition logic
class Rules {
 public:
  /// @brief Constructs a new Rules instance with the specified game map
  /// @param map The game map to use for boundary checking
  explicit Rules(const Map& map);

  /// @brief Checks if the snake has collided with itself or the map boundaries
  /// @param snake The snake to check for collision
  /// @return true if collision occurred, false otherwise
  bool check_collision(const Snake& snake) const;

  /// @brief Checks if the snake has consumed the food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return true if food was consumed, false otherwise
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake The snake whose state needs updating
  /// @param food The food whose state needs updating
  /// @param food_consumed Flag indicating if food was consumed
  void update_game_state(Snake& snake, Food& food, bool food_consumed) const;

 private:
  /// @brief The game map used for boundary checking
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_