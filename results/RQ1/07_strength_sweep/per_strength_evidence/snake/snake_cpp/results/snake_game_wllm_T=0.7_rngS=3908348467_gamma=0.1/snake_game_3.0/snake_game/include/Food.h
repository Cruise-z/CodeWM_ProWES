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
#include <cstdint>

/// @brief Food entity class that handles food generation and consumption logic
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates new food at a random position that doesn't collide with snake
  /// @param snake The snake to avoid when generating food
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  void Generate(const Snake& snake, int32_t map_width, int32_t map_height);

  /// @brief Consumes the food, returning its position
  /// @return The position where food was consumed
  Point Consume();

  /// @brief Gets the current food position
  /// @return The position of the food
  Point GetPosition() const;

  /// @brief Checks if food has been consumed
  /// @return True if food has been consumed, false otherwise
  bool IsConsumed() const;

 private:
  /// @brief The current position of the food
  Point position_;

  /// @brief Flag indicating whether food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_