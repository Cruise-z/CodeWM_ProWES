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

/// @brief Represents the food item in the game
class Food {
 public:
  /// @brief Constructs a new Food at the given position
  /// @param position The initial position of the food
  explicit Food(std::pair<int, int> position);

  /// @brief Generates new food at a random position within the map boundaries
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  void generate(int map_width, int map_height);

  /// @brief Consumes the food, returning its position
  /// @return The position where the food was consumed
  std::pair<int, int> consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food
  std::pair<int, int> get_position() const;

 private:
  /// @brief The position of the food
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_