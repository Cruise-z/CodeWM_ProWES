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
#include <utility>

/// @brief Represents a food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random valid position on the map
  /// @param map The game map where food will be generated
  void Generate(const Map& map);

  /// @brief Consumes the food (e.g., removes it from the game)
  void Consume();

  /// @brief Checks if the food is currently active/visible in the game
  /// @return true if food exists, false otherwise
  bool IsConsumed() const;

  /// @brief Gets the food's position
  /// @return The position as a Point (x, y)
  std::pair<int, int> GetPosition() const;

 private:
  /// @brief The position of the food on the map
  std::pair<int, int> position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_