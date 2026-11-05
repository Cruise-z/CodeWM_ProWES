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
#include <utility>

/// @brief Game rules and state transition logic
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with itself or boundaries
  /// @param snake_positions Current positions of snake segments
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(const std::vector<std::pair<int, int>>& snake_positions,
                      int map_width,
                      int map_height) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake_head_position Position of the snake head
  /// @param food_position Position of the food
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(const std::pair<int, int>& snake_head_position,
                            const std::pair<int, int>& food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake_positions Current positions of snake segments
  /// @param food_position Current food position
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  /// @return True if game should continue, false if game over
  bool UpdateGameState(std::vector<std::pair<int, int>>& snake_positions,
                       std::pair<int, int>& food_position,
                       int map_width,
                       int map_height) const;

 private:
  /// @brief Default size of the snake
  static constexpr int kDefaultSnakeSize = 1;
};

#endif  // INCLUDE_RULES_H_