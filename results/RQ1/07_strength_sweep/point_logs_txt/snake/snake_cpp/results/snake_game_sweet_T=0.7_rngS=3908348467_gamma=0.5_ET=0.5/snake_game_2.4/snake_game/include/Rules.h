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
#include <vector>
#include <utility>

/// @brief Game rules engine class
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with boundaries or itself
  /// @param snake_segments Current positions of all snake segments
  /// @param head_position Current head position of the snake
  /// @param map_bounds Dimensions of the game map
  /// @return True if collision occurred, false otherwise
  bool check_collision(const std::vector<std::pair<int, int>>& snake_segments,
                       const std::pair<int, int>& head_position,
                       const std::pair<int, int>& map_bounds) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake_head_position Current head position of the snake
  /// @param food_position Current position of the food
  /// @return True if food was consumed, false otherwise
  bool check_food_consumption(const std::pair<int, int>& snake_head_position,
                              const std::pair<int, int>& food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake object
  /// @param food Reference to the food object
  /// @param map Reference to the map object
  void update_game_state(Snake& snake,
                         Food& food,
                         const Map& map);

 private:
  /// @brief Default number of moves before game over due to no food consumption
  static constexpr int kMaxMovesWithoutFood = 100;
  
  /// @brief Counter for moves without food consumption
  int moves_without_food_;
};

#endif  // INCLUDE_RULES_H_