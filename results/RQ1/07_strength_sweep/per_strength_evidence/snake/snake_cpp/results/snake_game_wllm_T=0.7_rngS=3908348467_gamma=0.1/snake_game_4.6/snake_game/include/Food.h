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
using Position = std::pair<int, int>;

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  Food();

  /// @brief Constructs a new Food instance at the given position
  /// @param position The position where the food should be placed
  explicit Food(const Position& position);

  /// @brief Generates new food at a random position on the map
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  void Generate(int map_width, int map_height);

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position GetPosition() const;

  /// @brief Checks if the food has been consumed
  /// @return True if the food has been consumed, false otherwise
  bool IsConsumed() const;

  /// @brief Marks the food as consumed
  void Consume();

 private:
  /// @brief The position of the food
  Position position_;

  /// @brief Whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_