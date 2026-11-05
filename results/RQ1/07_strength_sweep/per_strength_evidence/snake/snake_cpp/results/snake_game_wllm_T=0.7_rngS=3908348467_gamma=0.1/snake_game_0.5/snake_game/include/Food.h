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

  /// @brief Generates new food at a random position that doesn't overlap with the snake
  /// @param snake The snake object to avoid when generating food
  void Generate(const Snake& snake);

  /// @brief Consumes the food (returns true if food was consumed)
  /// @return True if food was consumed, false otherwise
  bool Consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food as a Point
  Point GetPosition() const;

  /// @brief Checks if food is currently available
  /// @return True if food exists, false otherwise
  bool IsAvailable() const;

 private:
  /// @brief The position of the food
  Point position_;
  
  /// @brief Flag indicating whether food is currently available
  bool is_available_;
  
  /// @brief Width of the game map
  int32_t map_width_;
  
  /// @brief Height of the game map
  int32_t map_height_;
  
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
  
  /// @brief Uniform distribution for random positions
  std::uniform_int_distribution<int32_t> x_dist_;
  std::uniform_int_distribution<int32_t> y_dist_;
};

#endif  // INCLUDE_FOOD_H_