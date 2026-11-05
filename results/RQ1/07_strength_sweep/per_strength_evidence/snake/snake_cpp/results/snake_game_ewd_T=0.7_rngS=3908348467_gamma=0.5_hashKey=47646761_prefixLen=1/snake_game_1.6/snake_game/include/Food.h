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

/// @brief Represents the food entity in the game
class Food {
 public:
  /// @brief Constructs a new food item at the specified position
  /// @param position Initial position of the food
  explicit Food(std::pair<int, int> position);

  /// @brief Generates new food at a random position within the map bounds
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void Generate(int map_width, int map_height);

  /// @brief Consumes the food, returning its position
  /// @return Position where the food was consumed
  std::pair<int, int> Consume();

  /// @brief Gets the current position of the food
  /// @return Pair representing (row, column) of the food position
  std::pair<int, int> GetPosition() const;

  /// @brief Checks if food exists (has not been consumed)
  /// @return True if food exists, false otherwise
  bool Exists() const;

 private:
  /// @brief Position of the food
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food exists
  bool exists_;
};

#endif  // INCLUDE_FOOD_H_