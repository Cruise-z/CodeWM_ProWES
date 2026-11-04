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

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position on the map, avoiding snake body
  /// @param map The game map
  /// @param snake The snake entity
  void generate(const Map& map, const Snake& snake);

  /// @brief Consumes the food, returning its position
  /// @return The position where food was consumed
  Position consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position getPosition() const;

  /// @brief Checks if food exists at the given position
  /// @param position The position to check
  /// @return True if food exists at the position, false otherwise
  bool isAtPosition(const Position& position) const;

 private:
  /// @brief The current position of the food
  Position position_;
};

#endif  // INCLUDE_FOOD_H_