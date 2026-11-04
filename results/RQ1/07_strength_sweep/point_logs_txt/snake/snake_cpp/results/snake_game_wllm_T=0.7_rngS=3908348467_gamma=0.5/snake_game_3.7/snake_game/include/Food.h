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

/// @brief Food entity class that manages food generation and consumption
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  Food(uint16_t map_width, uint16_t map_height);

  /// @brief Constructs a new Food instance at a specified position
  /// @param position The initial position of the food
  explicit Food(const Position& position);

  /// @brief Generates new food at a random position that doesn't collide with the snake
  /// @param snake The snake entity to avoid when generating food
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  void generate(const Snake& snake, uint16_t map_width, uint16_t map_height);

  /// @brief Consumes the food, returning its position
  /// @return The position where the food was consumed
  Position consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position get_position() const;

  /// @brief Checks if food exists at the given position
  /// @param position The position to check
  /// @return True if food exists at the given position, false otherwise
  bool is_at_position(const Position& position) const;

 private:
  /// @brief The current position of the food
  Position position_;

  /// @brief Random number generator for food placement
  mutable std::mt19937 rng_;

  /// @brief Uniform distribution for random number generation
  mutable std::uniform_int_distribution<uint16_t> dist_x_;
  mutable std::uniform_int_distribution<uint16_t> dist_y_;
};

#endif  // INCLUDE_FOOD_H_