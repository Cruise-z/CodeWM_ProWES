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
#include <utility>

/// @brief Represents a point in the game grid
using Position = std::pair<int, int>;

/// @brief Represents the food entity in the game
class Food {
 public:
  /// @brief Construct a new Food object at a random position
  Food();

  /// @brief Generate new food at a random position that doesn't overlap with snake
  /// @param snake The snake to avoid when generating food
  void generate(const Snake& snake);

  /// @brief Consume the food (typically called when snake eats it)
  void consume();

  /// @brief Set the food's position
  /// @param position The new position to set
  void set_position(const Position& position);

  /// @brief Get the food's current position
  /// @return The current position of the food
  Position get_position() const;

  /// @brief Check if food is currently present (not consumed)
  /// @return true if food exists, false otherwise
  bool is_active() const;

 private:
  /// @brief The food's position
  Position position_;

  /// @brief Flag indicating whether food is currently active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_