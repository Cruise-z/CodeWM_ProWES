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
#include "Map.h"

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Food entity that handles generation and consumption logic
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random valid position on the map
  /// @param map The game map where food should be generated
  void generate(const Map& map);

  /// @brief Consumes the food, returning its position
  /// @return The position where food was consumed
  Position consume();

  /// @brief Gets the current position of the food
  /// @return The food position as a pair of integers
  Position getPosition() const;

  /// @brief Checks if food has been consumed
  /// @return True if food has been consumed, false otherwise
  bool isConsumed() const;

 private:
  /// @brief The position of the food on the game map
  Position position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_