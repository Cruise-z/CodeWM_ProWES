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

/// @brief Food entity class representing food items in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position within the given boundaries
  /// @param width The width of the game map
  /// @param height The height of the game map
  /// @return Pair of coordinates representing the food position
  std::pair<int, int> Generate(int width, int height);

  /// @brief Consumes the current food item
  /// @return True if food was consumed, false if no food exists
  bool Consume();

  /// @brief Checks if food is currently present
  /// @return True if food exists, false otherwise
  bool IsPresent() const;

 private:
  /// @brief Position of the current food item
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food is currently present
  bool present_;
};

#endif  // INCLUDE_FOOD_H_