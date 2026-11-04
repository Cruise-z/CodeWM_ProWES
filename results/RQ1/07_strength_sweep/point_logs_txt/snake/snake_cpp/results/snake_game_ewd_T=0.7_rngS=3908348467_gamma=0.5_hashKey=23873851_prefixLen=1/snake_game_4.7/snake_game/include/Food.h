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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include <utility>

namespace snake_game {

/// @brief Represents the food item in the game, handling generation and consumption.
class Food {
 public:
  /// @brief Constructs a new Food instance.
  Food();

  /// @brief Generates food at a random position that is not occupied by the snake.
  /// @param snake_segments Vector of snake segments to avoid when generating food.
  void Generate(const std::vector<std::pair<int, int>>& snake_segments);

  /// @brief Checks if the food has been consumed (e.g., by the snake head).
  /// @param snake_head_position The current head position of the snake.
  /// @return True if the food position matches the snake head position, false otherwise.
  bool IsConsumed(const std::pair<int, int>& snake_head_position) const;

  /// @brief Gets the current position of the food.
  /// @return Pair representing (row, column) of the food position.
  std::pair<int, int> GetPosition() const;

  /// @brief Resets the food to an invalid state (no position).
  void Reset();

 private:
  /// @brief Current position of the food.
  std::pair<int, int> position_;
};

}  // namespace snake_game

#endif  // INCLUDE_FOOD_H_