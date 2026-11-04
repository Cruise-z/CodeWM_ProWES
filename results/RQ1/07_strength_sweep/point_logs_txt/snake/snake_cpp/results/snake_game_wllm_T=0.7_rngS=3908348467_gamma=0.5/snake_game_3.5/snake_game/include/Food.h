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

#include "Snake.h"
#include "Map.h"
#include <random>
#include <utility>

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Food entity that appears on the game map and can be consumed by the snake
class Food {
 public:
  /// @brief Constructs a new Food at a random position
  /// @param map The game map to generate food within
  explicit Food(const Map& map);

  /// @brief Constructs a new Food at the specified position
  /// @param position The position to place the food
  explicit Food(const Position& position);

  /// @brief Generates new food at a random position that doesn't overlap with the snake
  /// @param map The game map to generate food within
  /// @param snake The snake to avoid overlapping with
  void generate(const Map& map, const Snake& snake);

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position get_position() const;

  /// @brief Checks if the food has been consumed
  /// @return True if the food has been consumed, false otherwise
  bool is_consumed() const;

  /// @brief Marks the food as consumed
  void consume();

 private:
  /// @brief The position of the food on the game grid
  Position position_;

  /// @brief Whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_