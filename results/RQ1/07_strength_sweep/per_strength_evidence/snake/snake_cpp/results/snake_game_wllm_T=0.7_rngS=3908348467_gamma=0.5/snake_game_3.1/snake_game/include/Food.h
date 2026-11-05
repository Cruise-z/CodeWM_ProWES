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

#include "Game.h"

/// @brief Position struct to represent coordinates
struct Position {
  int x;
  int y;
};

/// @brief Food entity class that handles generation and consumption
class Food {
 public:
  /// @brief Constructs a new Food instance with default inactive state
  Food();

  /// @brief Generates food at the specified position
  /// @param position The position to generate the food at
  void Generate(Position position);

  /// @brief Consumes the food if it is active
  /// @return True if food was consumed, false otherwise
  bool Consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food, or invalid position if not active
  Position GetPosition() const;

  /// @brief Checks if the food is currently active (visible/available)
  /// @return True if food is active, false otherwise
  bool IsActive() const;

 private:
  /// @brief The position of the food
  Position position_;

  /// @brief Whether the food is currently active (visible/available)
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_