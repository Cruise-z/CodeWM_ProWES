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
#include <cstdint>
#include <random>

/// @brief Food entity class representing the items the snake can consume
class Food {
 public:
  /// @brief Constructs a new food item at a random position
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  Food(int32_t map_width, int32_t map_height);

  /// @brief Generates a new food position that doesn't overlap with the snake
  /// @param snake The snake whose position should be avoided
  void Generate(const Snake& snake);

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Point GetPosition() const;

  /// @brief Checks if the snake has consumed this food
  /// @param snake_head The head position of the snake
  /// @return True if the snake head is at the food position, false otherwise
  bool IsConsumed(const Point& snake_head) const;

 private:
  /// @brief The position of the food
  Point position_;
  
  /// @brief Width of the game map
  int32_t map_width_;
  
  /// @brief Height of the game map
  int32_t map_height_;
  
  /// @brief Random number generator for positioning
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_