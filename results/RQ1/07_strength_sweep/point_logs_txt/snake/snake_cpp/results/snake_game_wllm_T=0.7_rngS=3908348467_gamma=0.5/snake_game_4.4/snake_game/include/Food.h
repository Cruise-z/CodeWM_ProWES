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

/// @brief Food entity class that handles generation and consumption
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  Food();

  /// @brief Constructs a new Food instance at the specified position
  /// @param position The initial position of the food
  explicit Food(const Position& position);

  /// @brief Generates new food at a random position not occupied by the snake
  /// @param snake The snake to avoid when generating food
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  void generate(const Snake& snake, int map_width, int map_height);

  /// @brief Consumes the food, making it disappear
  void consume();

  /// @brief Checks if the food has been consumed
  /// @return True if food is consumed, false otherwise
  bool is_consumed() const;

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position get_position() const;

 private:
  /// @brief Position of the food
  Position position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;

  /// @brief Random number generator for food placement
  mutable std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_