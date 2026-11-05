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

/// @brief Game rules engine class handling game state transitions and validations
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if the snake has collided with boundaries or itself
  /// @param snake_positions Vector of snake segment positions
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  /// @param optional_new_head_position Optional new head position to check for collision
  /// @return True if collision detected, false otherwise
  bool CheckCollision(const std::vector<std::pair<int, int>>& snake_positions,
                      int map_width,
                      int map_height,
                      const std::pair<int, int>& optional_new_head_position = std::make_pair(-1, -1)) const;

  /// @brief Checks if the snake has consumed food
  /// @param snake_positions Vector of snake segment positions
  /// @param food_position Position of the food item
  /// @return True if food consumption occurred, false otherwise
  bool CheckFoodConsumption(const std::vector<std::pair<int, int>>& snake_positions,
                            const std::pair<int, int>& food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake_positions Vector of snake segment positions
  /// @param food_position Position of the food item
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  /// @param score Reference to the current score to update
  /// @param game_over Reference to the game over flag to update
  /// @param food_consumed Reference to the food consumed flag to update
  void UpdateGameState(const std::vector<std::pair<int, int>>& snake_positions,
                       const std::pair<int, int>& food_position,
                       int map_width,
                       int map_height,
                       int& score,
                       bool& game_over,
                       bool& food_consumed) const;

 private:
  /// @brief Default constructor - intentionally left empty
  /// @note This class is stateless, so no member variables are needed
};

#endif  // INCLUDE_RULES_H_