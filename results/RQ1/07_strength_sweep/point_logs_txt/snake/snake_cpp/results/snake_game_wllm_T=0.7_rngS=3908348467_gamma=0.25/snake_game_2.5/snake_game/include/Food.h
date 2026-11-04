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
#include <random>

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  Food();

  /// @brief Generates new food at a random position that doesn't overlap with the snake
  /// @param snake The snake whose position should be avoided
  void Generate(const Snake& snake);

  /// @brief Consumes the food, returning its position
  /// @return The position where the food was consumed
  Point Consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food as a Point
  Point GetPosition() const;

  /// @brief Checks if food has been consumed
  /// @return True if food has been consumed, false otherwise
  bool IsConsumed() const;

 private:
  /// @brief The position of the food item
  Point position_;

  /// @brief Flag indicating whether the food has been consumed
  bool is_consumed_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_