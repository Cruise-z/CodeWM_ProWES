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
  /// @brief Constructs a new Food object at the given position
  /// @param position The position where the food appears
  explicit Food(std::pair<int, int> position);

  /// @brief Generates new food at a random position
  /// @param max_x Maximum x coordinate for generation
  /// @param max_y Maximum y coordinate for generation
  void generate(int max_x, int max_y);

  /// @brief Consumes the food (typically called when snake eats it)
  void consume();

  /// @brief Gets the current position of the food
  /// @return The position as a pair of integers
  std::pair<int, int> get_position() const;

  /// @brief Checks if food is currently present
  /// @return True if food exists, false otherwise
  bool is_active() const;

 private:
  /// @brief The position of the food
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food is active (visible/present)
  bool active_;
};

#endif  // INCLUDE_FOOD_H_