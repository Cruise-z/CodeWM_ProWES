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

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  /// @param map The game map to generate food within
  explicit Food(const Map& map);

  /// @brief Generates new food at a random position not occupied by the snake
  /// @param map The game map to generate food within
  /// @param snake_positions The positions occupied by the snake
  void Generate(const Map& map, const std::vector<Position>& snake_positions);

  /// @brief Consumes the food, returning its position
  /// @return The position where the food was consumed
  Position Consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position GetPosition() const;

 private:
  /// @brief The position of the food
  Position position_;
};

#endif  // INCLUDE_FOOD_H_