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
#include "Snake.h"
#include <cstdlib>
#include <ctime>

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position on the map
  /// @param map The game map where food should be generated
  void Generate(const Map& map);

  /// @brief Consumes the food (removes it from the game)
  void Consume();

  /// @brief Sets the food's position
  /// @param position The new position of the food
  void SetPosition(const Point& position);

  /// @brief Gets the food's current position
  /// @return The position of the food
  Point GetPosition() const;

  /// @brief Checks if food is currently active (not consumed)
  /// @return True if food exists, false otherwise
  bool IsAlive() const;

 private:
  /// @brief The position of the food
  Point position_;

  /// @brief Flag indicating if food is currently active
  bool is_alive_;
};

#endif  // INCLUDE_FOOD_H_