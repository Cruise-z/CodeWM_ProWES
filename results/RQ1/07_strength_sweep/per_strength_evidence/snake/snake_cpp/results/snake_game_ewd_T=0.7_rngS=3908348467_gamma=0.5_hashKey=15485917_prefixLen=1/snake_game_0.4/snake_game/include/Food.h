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

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Position type alias for clarity
  using Position = std::pair<int, int>;

  /// @brief Constructs a new Food item at the specified position
  /// @param position Initial position of the food
  explicit Food(const Position& position);

  /// @brief Generates new food at a random position
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void Generate(int map_width, int map_height);

  /// @brief Consumes the food, returning its position
  /// @return Position where food was consumed
  Position Consume();

  /// @brief Gets the current position of the food
  /// @return Position as (x, y) pair
  Position GetPosition() const;

  /// @brief Checks if food is currently present (not consumed)
  /// @return True if food exists, false otherwise
  bool IsPresent() const;

 private:
  /// @brief Current position of the food
  Position position_;

  /// @brief Flag indicating whether food is currently present
  bool is_present_;
};

#endif  // INCLUDE_FOOD_H_