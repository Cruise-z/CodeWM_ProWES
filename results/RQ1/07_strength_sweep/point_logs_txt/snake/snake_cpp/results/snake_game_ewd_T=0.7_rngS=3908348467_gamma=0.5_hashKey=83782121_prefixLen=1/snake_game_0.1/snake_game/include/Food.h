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
#include "Snake.h"
#include <utility>

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random valid position on the map
  /// @param map Reference to the game map to generate food on
  void Generate(const Map& map);

  /// @brief Checks if the food has been consumed by the snake
  /// @param snake Reference to the snake to check against
  /// @return True if the food position matches the snake's head position, false otherwise
  bool IsConsumed(const Snake& snake) const;

  /// @brief Gets the food's current position
  /// @return Position as a pair of integers (x, y)
  std::pair<int, int> GetPosition() const;

 private:
  /// @brief The current position of the food
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_