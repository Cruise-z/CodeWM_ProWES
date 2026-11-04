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
#include <random>

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates new food at a random position
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  /// @param snake_positions Positions of snake segments to avoid placing food on top of
  void Generate(int map_width, int map_height, const std::vector<Point>& snake_positions);

  /// @brief Checks if the food has been consumed
  /// @return True if food was consumed, false otherwise
  bool IsConsumed() const;

  /// @brief Consumes the food (marks it as eaten)
  void Consume();

  /// @brief Gets the current position of the food
  /// @return The food position as a Point
  Point GetPosition() const;

 private:
  /// @brief The position of the food
  Point position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_