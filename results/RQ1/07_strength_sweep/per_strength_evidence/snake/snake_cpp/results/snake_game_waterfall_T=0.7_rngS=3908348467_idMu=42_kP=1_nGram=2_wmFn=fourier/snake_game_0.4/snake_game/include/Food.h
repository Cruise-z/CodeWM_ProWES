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

/// @brief Food item class for the snake game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position on the map
  void Generate();

  /// @brief Consumes the food (typically called when snake eats it)
  void Consume();

  /// @brief Gets the current position of the food
  /// @return The position as a Position struct
  Position GetPosition() const;

  /// @brief Sets the position of the food
  /// @param position The new position
  void SetPosition(const Position& position);

  /// @brief Checks if food is currently active (not consumed)
  /// @return True if food exists, false otherwise
  bool IsConsumed() const;

 private:
  /// @brief Position of the food on the game map
  Position position_;

  /// @brief Flag indicating whether food has been consumed
  bool consumed_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_