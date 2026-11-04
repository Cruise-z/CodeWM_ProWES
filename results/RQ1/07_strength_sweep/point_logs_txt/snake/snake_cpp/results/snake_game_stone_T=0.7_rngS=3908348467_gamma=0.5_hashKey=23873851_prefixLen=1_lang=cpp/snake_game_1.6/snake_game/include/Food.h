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

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  Food();

  /// @brief Generates new food at a random position on the map
  /// @param map The game map to generate food on
  void Generate(const Map& map);

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position GetPosition() const;

  /// @brief Sets the position of the food
  /// @param position The new position to set
  void SetPosition(const Position& position);

  /// @brief Checks if the food has been consumed
  /// @return True if consumed, false otherwise
  bool IsConsumed() const;

  /// @brief Marks the food as consumed
  void Consume();

 private:
  /// @brief The position of the food
  Position position_;

  /// @brief Flag indicating if the food has been consumed
  bool consumed_;

  /// @brief Random number generator for food placement
  static std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_