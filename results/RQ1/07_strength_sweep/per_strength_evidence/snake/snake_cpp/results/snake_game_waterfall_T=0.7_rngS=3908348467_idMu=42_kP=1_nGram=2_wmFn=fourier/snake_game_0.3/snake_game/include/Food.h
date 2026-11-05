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

/// @brief Food item class
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position on the map
  void Generate(const Map& map);

  /// @brief Consumes the food (removes it from the game)
  void Consume();

  /// @brief Gets the current position of the food
  /// @return The food position
  Position GetPosition() const;

  /// @brief Checks if food is currently present
  /// @return True if food exists, false otherwise
  bool IsPresent() const;

 private:
  /// @brief Current position of the food
  Position position_;

  /// @brief Flag indicating whether food is currently present
  bool is_present_;
  
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_