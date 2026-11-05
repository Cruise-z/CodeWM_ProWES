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

/// @brief Represents the food item in the game that the snake can consume.
class Food {
 public:
  /// @brief Constructs a new Food item at a random position.
  Food();

  /// @brief Constructs a new Food item at the specified position.
  /// @param position The x,y coordinates where the food should be placed.
  explicit Food(std::pair<int, int> position);

  /// @brief Generates a new random position for the food on the game map.
  /// @param map_width The width of the game map.
  /// @param map_height The height of the game map.
  void generate(int map_width, int map_height);

  /// @brief Gets the current position of the food.
  /// @return The x,y coordinates of the food.
  std::pair<int, int> get_position() const;

  /// @brief Checks if the food has been consumed.
  /// @return True if the food has been consumed, false otherwise.
  bool is_consumed() const;

  /// @brief Marks the food as consumed.
  void consume();

 private:
  /// @brief The x,y coordinates of the food.
  std::pair<int, int> position_;

  /// @brief Flag indicating whether the food has been consumed.
  bool consumed_;
};

}  // namespace snake_game

#endif  // INCLUDE_FOOD_H_