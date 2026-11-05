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
#include <vector>
#include <utility>

/// @brief Game rules engine class
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with boundaries or itself
  /// @param snake_positions Vector of snake segment positions
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  /// @return True if collision occurred, false otherwise
  bool check_collision(const std::vector<std::pair<int, int>>& snake_positions,
                       int map_width,
                       int map_height) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake_positions Vector of snake segment positions
  /// @param food_position Position of the food item
  /// @return True if food was consumed, false otherwise
  bool check_food_consumption(const std::vector<std::pair<int, int>>& snake_positions,
                              std::pair<int, int> food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake object
  /// @param food Reference to the food object
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void update_game_state(Snake& snake,
                         Food& food,
                         int map_width,
                         int map_height) const;

 private:
  /// @brief Default game over condition flag
  static constexpr bool kDefaultGameOver = false;
};

#endif  // INCLUDE_RULES_H_