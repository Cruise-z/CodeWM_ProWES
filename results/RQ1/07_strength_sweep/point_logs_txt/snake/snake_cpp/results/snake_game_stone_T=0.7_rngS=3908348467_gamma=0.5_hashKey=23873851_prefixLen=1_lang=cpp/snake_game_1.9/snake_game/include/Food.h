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

/// @brief Represents food in the game
class Food {
 public:
  /// @brief Constructs a new Food object at the specified position
  /// @param position Initial position of the food
  explicit Food(std::pair<int, int> position);

  /// @brief Generates new food at a random position within the map boundaries
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void generate(int map_width, int map_height);

  /// @brief Gets the current position of the food
  /// @return Pair representing the x and y coordinates of the food
  std::pair<int, int> get_position() const;

  /// @brief Consumes the food (typically called when snake eats it)
  void consume();

  /// @brief Checks if the food has been consumed
  /// @return True if food has been consumed, false otherwise
  bool is_consumed() const;

 private:
  /// @brief Position of the food
  std::pair<int, int> position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_