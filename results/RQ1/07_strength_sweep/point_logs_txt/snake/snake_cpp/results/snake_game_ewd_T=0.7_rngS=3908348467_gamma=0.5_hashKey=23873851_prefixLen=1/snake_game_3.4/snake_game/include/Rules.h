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

/// @brief Game rules engine that handles game logic and state transitions
class Rules {
 public:
  /// @brief Position type alias
  using Position = std::pair<int, int>;

  /// @brief Construct a new Rules object
  Rules();

  /// @brief Check if snake collides with boundaries or itself
  /// @param snake The snake to check
  /// @param map The game map
  /// @return True if collision occurs, false otherwise
  bool check_collision(const Snake& snake, const Map& map) const;

  /// @brief Check if snake has consumed food
  /// @param snake The snake to check
  /// @param food The food to check
  /// @return True if snake head is at food position, false otherwise
  bool check_food_consumption(const Snake& snake, const Food& food) const;

  /// @brief Update game state based on current conditions
  /// @param snake The snake to update
  /// @param food The food to update
  /// @param map The game map
  /// @return True if game should continue, false if game over
  bool update_game_state(Snake& snake, Food& food, const Map& map);

 private:
  /// @brief Flag indicating if game is currently over
  bool game_over_;
};

}  // namespace snake_game

#endif  // INCLUDE_RULES_H_