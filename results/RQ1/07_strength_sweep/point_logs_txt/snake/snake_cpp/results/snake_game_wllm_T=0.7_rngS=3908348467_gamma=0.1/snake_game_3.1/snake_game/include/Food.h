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
#include "Map.h"
#include <random>

/// @brief Food entity managing food items in the game
class Food {
 public:
  /// @brief Constructs a new Food instance with default settings
  Food();

  /// @brief Generates a new food item at a random position on the map
  /// @param map The game map to generate food on
  /// @param snake The snake to avoid placing food on top of
  void Generate(const Map& map, const Snake& snake);

  /// @brief Consumes the current food item (removes it from the game)
  void Consume();

  /// @brief Checks if the given position contains food
  /// @param position The position to check
  /// @return True if the position contains food, false otherwise
  bool IsAtPosition(const Position& position) const;

  /// @brief Gets the current position of the food item
  /// @return The position of the food item
  Position GetPosition() const;

 private:
  /// @brief The position of the current food item
  Position position_;
  
  /// @brief Flag indicating whether food is currently active/visible
  bool is_active_;
  
  /// @brief Random number generator for food placement
  mutable std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_