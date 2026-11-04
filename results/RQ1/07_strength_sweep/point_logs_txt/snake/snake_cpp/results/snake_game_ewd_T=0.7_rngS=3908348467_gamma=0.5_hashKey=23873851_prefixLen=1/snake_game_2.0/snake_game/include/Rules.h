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

/// @brief Game rules and state transition engine
class Rules {
 public:
  /// @brief Construct a new Rules object
  Rules();

  /// @brief Check if snake has collided with itself or boundaries
  /// @param snake Snake entity to check
  /// @param map Game map boundaries
  /// @return True if collision occurred, false otherwise
  bool check_collision(const Snake& snake, const Map& map) const;

  /// @brief Check if snake has consumed food
  /// @param snake Snake entity
  /// @param food Food entity
  /// @return True if food was consumed, false otherwise
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /// @brief Update game state based on current conditions
  /// @param snake Snake entity to potentially grow
  /// @param food Food entity to potentially consume
  /// @param map Game map for boundary checking
  /// @return True if game should continue, false if game over
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating if game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_