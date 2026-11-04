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

#include <utility>
#include <vector>

/// @brief Game rules engine class handling game state transitions and validations
class Rules {
 public:
  /// @brief Constructs a new Rules instance
  Rules();

  /// @brief Checks if a given position collides with snake body or boundaries
  /// @param position The position to check for collision
  /// @param snake_positions Current positions of all snake segments
  /// @return True if collision occurs, false otherwise
  bool CheckCollision(const std::pair<int, int>& position,
                      const std::vector<std::pair<int, int>>& snake_positions) const;

  /// @brief Checks if snake has consumed food
  /// @param snake_head Position of snake head
  /// @param food_position Position of food
  /// @return True if food is consumed, false otherwise
  bool CheckFoodConsumption(const std::pair<int, int>& snake_head,
                            const std::pair<int, int>& food_position) const;

  /// @brief Updates game state based on current conditions
  /// @param snake_positions Current positions of all snake segments
  /// @param food_position Current food position
  /// @param score Reference to score variable to update
  /// @param game_over Reference to game over flag to update
  void UpdateGameState(const std::vector<std::pair<int, int>>& snake_positions,
                       const std::pair<int, int>& food_position,
                       int& score,
                       bool& game_over) const;

 private:
  /// @brief Width of the game map
  static constexpr int kMapWidth = 20;

  /// @brief Height of the game map
  static constexpr int kMapHeight = 20;
};

#endif  // INCLUDE_RULES_H_