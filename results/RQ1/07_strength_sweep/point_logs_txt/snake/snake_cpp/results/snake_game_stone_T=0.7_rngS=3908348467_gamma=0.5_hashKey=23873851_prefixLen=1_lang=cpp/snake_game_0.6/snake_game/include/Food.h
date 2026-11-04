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
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  Food(int32_t map_width, int32_t map_height);

  /// @brief Generates new food at a random position not occupied by the snake
  /// @param snake The snake to avoid when generating food
  void Generate(const Snake& snake);

  /// @brief Consumes the food, returning its position
  /// @return Position where food was consumed
  Point Consume();

  /// @brief Gets the current position of the food
  /// @return Food position
  Point GetPosition() const;

  /// @brief Checks if food has been consumed
  /// @return True if food is consumed, false otherwise
  bool IsConsumed() const;

 private:
  /// @brief Position of the food
  Point position_;
  
  /// @brief Flag indicating if food has been consumed
  bool consumed_;
  
  /// @brief Width of the game map
  int32_t map_width_;
  
  /// @brief Height of the game map
  int32_t map_height_;
  
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
  
  /// @brief Uniform distribution for random positions
  std::uniform_int_distribution<int32_t> dist_x_;
  std::uniform_int_distribution<int32_t> dist_y_;
};

#endif  // INCLUDE_FOOD_H_