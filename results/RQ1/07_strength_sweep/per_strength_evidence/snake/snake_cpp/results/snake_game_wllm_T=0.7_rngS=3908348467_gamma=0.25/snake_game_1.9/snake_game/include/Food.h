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

#include "Map.h"
#include <random>

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random valid position on the map
  /// @param map_size The size of the game map
  /// @return The position where food was generated
  Position Generate(const Position& map_size);

  /// @brief Consumes the food, returning true if successful
  /// @return True if food was consumed, false otherwise
  bool Consume();

  /// @brief Checks if food is currently available
  /// @return True if food is available, false otherwise
  bool IsAvailable() const;

 private:
  /// @brief The current position of the food
  Position position_;

  /// @brief Flag indicating whether food is currently available
  bool is_available_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_