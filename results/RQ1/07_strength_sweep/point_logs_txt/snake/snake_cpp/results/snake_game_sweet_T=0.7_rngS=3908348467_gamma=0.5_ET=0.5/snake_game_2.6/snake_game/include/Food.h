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

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at the specified position
  /// @param x X coordinate of the food position
  /// @param y Y coordinate of the food position
  void generate(int x, int y);

  /// @brief Consumes the food and marks it as inactive
  /// @return True if food was successfully consumed, false otherwise
  bool consume();

  /// @brief Gets the current position of the food
  /// @return Pair of coordinates representing food position, or (-1, -1) if inactive
  std::pair<int, int> get_position() const;

 private:
  /// @brief Position of the food item
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food is currently active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_