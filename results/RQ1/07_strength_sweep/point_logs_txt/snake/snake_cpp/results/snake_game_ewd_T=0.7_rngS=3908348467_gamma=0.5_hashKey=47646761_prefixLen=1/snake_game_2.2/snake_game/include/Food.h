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

#include "Map.h"
#include <utility>

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Constructs a food item at the specified position
  /// @param position The position where the food is located
  explicit Food(const Point& position = {0, 0});

  /// @brief Generates new food at a random position on the map
  /// @param map The game map to generate food on
  void Generate(const Map& map);

  /// @brief Consumes the food, returning its position
  /// @return Position of the consumed food
  Point Consume();

  /// @brief Gets the current position of the food
  /// @return Position of the food
  Point GetPosition() const;

 private:
  /// @brief The position of the food
  Point position_;
};

#endif  // INCLUDE_FOOD_H_