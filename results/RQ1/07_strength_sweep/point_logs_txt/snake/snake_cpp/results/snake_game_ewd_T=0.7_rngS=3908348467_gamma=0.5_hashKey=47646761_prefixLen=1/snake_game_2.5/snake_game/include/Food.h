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
#include <utility>

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Constructs a food item at the specified position
  /// @param position The position of the food item
  explicit Food(const Point& position = {0, 0});

  /// @brief Generates a new food position on the map
  /// @param map The game map to generate food on
  void Generate(const Map& map);

  /// @brief Consumes the food item
  /// @return True if food was consumed, false otherwise
  bool Consume();

  /// @brief Gets the current position of the food
  /// @return The position of the food
  Point GetPosition() const;

  /// @brief Checks if food is currently active (not consumed)
  /// @return True if food is active, false otherwise
  bool IsActive() const;

 private:
  /// @brief The position of the food item
  Point position_;

  /// @brief Flag indicating if the food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_