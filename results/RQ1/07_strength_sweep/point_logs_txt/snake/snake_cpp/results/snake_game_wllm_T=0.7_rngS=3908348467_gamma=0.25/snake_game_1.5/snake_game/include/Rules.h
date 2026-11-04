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

  /// @brief Checks if the snake has collided with itself or the boundaries
  /// @param snake_position Current position of the snake
  /// @param map The game map to check boundaries against
  /// @return True if collision occurred, false otherwise
  bool CheckCollision(
      const std::vector<std::pair<int, int>>& snake_position,
      const class Map& map) const;

  /// @brief Checks if the snake has consumed the food
  /// @param snake_head_position The head position of the snake
  /// @param food_position The current position of the food
  /// @return True if food was consumed, false otherwise
  bool CheckFoodConsumption(
      const std::pair<int, int>& snake_head_position,
      const std::pair<int, int>& food_position) const;

  /// @brief Updates the game state based on current conditions
  /// @param snake Reference to the snake object to potentially grow
  /// @param food Reference to the food object to potentially consume
  /// @param map Reference to the game map
  /// @return True if game should continue, false if game over
  bool UpdateGameState(
      class Snake& snake,
      class Food& food,
      const class Map& map) const;

 private:
  /// @brief Flag indicating if the game is currently running
  bool is_running_;
};

#endif  // INCLUDE_RULES_H_