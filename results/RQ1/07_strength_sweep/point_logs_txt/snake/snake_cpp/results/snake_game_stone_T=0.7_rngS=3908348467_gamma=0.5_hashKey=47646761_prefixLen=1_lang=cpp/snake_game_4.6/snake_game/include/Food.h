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

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random valid position on the map
  /// @param map The game map to generate food on
  /// @return Position where food was generated
  std::pair<int, int> Generate(const Map& map);

  /// @brief Consumes the food and returns its position
  /// @return Position of the consumed food
  std::pair<int, int> Consume();

  /// @brief Checks if food has been consumed
  /// @return True if food has been consumed, false otherwise
  bool IsConsumed() const;

 private:
  /// @brief The position of the food
  std::pair<int, int> position_;

  /// @brief Flag indicating if food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_