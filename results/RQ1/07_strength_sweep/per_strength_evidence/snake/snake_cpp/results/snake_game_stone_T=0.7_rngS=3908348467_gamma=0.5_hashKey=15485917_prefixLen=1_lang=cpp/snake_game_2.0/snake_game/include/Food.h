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

#include "Point.h"
#include <random>

/// @brief Food entity class representing the food items in the game
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  Food(int map_width, int map_height);

  /// @brief Generates new food at a random position not occupied by the snake
  /// @param snake The snake object to avoid when generating food
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void Generate(const class Snake& snake, int map_width, int map_height);

  /// @brief Consumes the food, returning its position
  /// @return Position where the food was consumed
  Point Consume();

  /// @brief Gets the current position of the food
  /// @return Position of the food as a Point
  Point GetPosition() const;

  /// @brief Checks if food has been consumed
  /// @return True if food has been consumed, false otherwise
  bool IsConsumed() const;

 private:
  /// @brief Position of the food
  Point position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_