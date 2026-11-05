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

/// @brief Food entity that handles generation and consumption
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generate new food at a random position that doesn't collide with the snake
  /// @param snake The snake to avoid when generating food
  /// @param map The game map to constrain food position within
  void Generate(const Snake& snake, const Map& map);

  /// @brief Consume the current food item
  void Consume();

  /// @brief Check if food has been consumed
  /// @return True if food has been consumed, false otherwise
  bool IsConsumed() const;

  /// @brief Get the current position of the food
  /// @return Position of the food
  Position GetPosition() const;

 private:
  /// @brief Position of the current food item
  Position position_;

  /// @brief Flag indicating if the food has been consumed
  bool consumed_;

  /// @brief Random number generator for food placement
  mutable std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_