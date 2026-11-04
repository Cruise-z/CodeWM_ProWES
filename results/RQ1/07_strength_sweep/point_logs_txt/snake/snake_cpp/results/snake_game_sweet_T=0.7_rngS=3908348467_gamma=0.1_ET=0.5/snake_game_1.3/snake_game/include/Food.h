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

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  Food(int32_t map_width, int32_t map_height);

  /// @brief Constructs a new Food instance at a specific position
  /// @param position The initial position of the food
  explicit Food(const Point& position);

  /// @brief Generates new food at a random position that doesn't overlap with snake
  /// @param snake The snake object to avoid when generating food
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  void Generate(const Snake& snake, int32_t map_width, int32_t map_height);

  /// @brief Gets the current position of the food
  /// @return The position as a Point
  Point GetPosition() const;

  /// @brief Consumes the food (typically called when snake eats it)
  void Consume();

 private:
  /// @brief The position of the food
  Point position_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;

  /// @brief Flag indicating whether food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_