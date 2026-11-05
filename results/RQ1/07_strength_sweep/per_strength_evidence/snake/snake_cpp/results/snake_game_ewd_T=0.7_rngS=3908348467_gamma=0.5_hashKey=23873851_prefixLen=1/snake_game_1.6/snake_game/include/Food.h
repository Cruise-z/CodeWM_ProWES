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

/// @brief Food entity class that manages food generation and consumption
class Food {
 public:
  /// @brief Constructs a new Food instance with default settings
  Food();

  /// @brief Generates new food at a random position on the map that doesn't collide with snake
  /// @param map The game map to generate food on
  /// @param snake The snake to avoid when generating food
  void Generate(const Map& map, const Snake& snake);

  /// @brief Consumes the food (typically called when snake eats it)
  void Consume();

  /// @brief Gets the current position of the food
  /// @return Position of the food
  Position GetPosition() const;

  /// @brief Checks if food is currently available (not consumed)
  /// @return True if food exists, false otherwise
  bool IsAvailable() const;

  /// @brief Sets the position of the food
  /// @param position New food position
  void SetPosition(const Position& position);

 private:
  /// @brief The position of the food on the game map
  Position position_;

  /// @brief Flag indicating whether food is currently available
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_