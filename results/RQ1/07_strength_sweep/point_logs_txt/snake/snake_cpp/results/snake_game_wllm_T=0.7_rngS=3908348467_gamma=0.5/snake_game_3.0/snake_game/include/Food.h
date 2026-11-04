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

/// @brief Food entity class that manages food generation and consumption
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  Food();

  /// @brief Constructs a new Food instance at the specified position
  /// @param position The initial position of the food
  Food(const Position& position);

  /// @brief Generates food at a random position within the map boundaries
  /// @param map The game map to generate food within
  void Generate(const Map& map);

  /// @brief Sets the position of the food
  /// @param position The position to set the food at
  void SetPosition(const Position& position);

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Position GetPosition() const;

  /// @brief Consumes the food and returns whether it was successfully consumed
  /// @return True if the food was consumed, false if it was already consumed
  bool Consume();

  /// @brief Checks if the food is currently available (not consumed)
  /// @return True if the food is available, false otherwise
  bool IsAvailable() const;

 private:
  /// @brief The position of the food
  Position position_;

  /// @brief Whether the food is currently available for consumption
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_