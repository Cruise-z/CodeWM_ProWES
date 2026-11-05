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

namespace snake_game {

/// @brief Represents the food item in the game that the snake can consume.
class Food {
 public:
  /// @brief Default constructor initializes food at a random position.
  Food();

  /// @brief Generates new food at a random valid position on the map.
  /// @param max_row Maximum row coordinate allowed for food placement.
  /// @param max_col Maximum column coordinate allowed for food placement.
  void Generate(int max_row, int max_col);

  /// @brief Consumes the current food item, typically called when snake head collides with it.
  void Consume();

  /// @brief Checks if food has been consumed.
  /// @return True if food has been consumed, false otherwise.
  bool IsConsumed() const;

  /// @brief Gets the current position of the food.
  /// @return Pair of (row, column) coordinates representing the food position.
  std::pair<int, int> GetPosition() const;

 private:
  /// @brief Current position of the food item.
  std::pair<int, int> position_;

  /// @brief Flag indicating whether the food has been consumed.
  bool consumed_;

  /// @brief Random number generator for positioning food.
  std::mt19937 rng_;

  /// @brief Uniform distribution for generating random positions.
  std::uniform_int_distribution<int> row_dist_;
  std::uniform_int_distribution<int> col_dist_;
};

}  // namespace snake_game

#endif  // INCLUDE_FOOD_H_