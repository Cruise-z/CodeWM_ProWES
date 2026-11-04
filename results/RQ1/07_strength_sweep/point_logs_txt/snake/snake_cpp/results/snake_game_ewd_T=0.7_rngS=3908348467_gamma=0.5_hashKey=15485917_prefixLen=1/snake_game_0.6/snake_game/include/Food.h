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
  /// @param occupied_positions Positions already occupied by snake segments
  void Generate(int map_width, int map_height, 
                const std::vector<Point>& occupied_positions);

  /// @brief Checks if food has been consumed (this is a placeholder for actual logic)
  /// @return True if food was consumed, false otherwise
  bool Consume();

  /// @brief Gets the current position of the food
  /// @return The food position as a Point
  Point GetPosition() const;

 private:
  /// @brief The position of the food
  Point position_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_