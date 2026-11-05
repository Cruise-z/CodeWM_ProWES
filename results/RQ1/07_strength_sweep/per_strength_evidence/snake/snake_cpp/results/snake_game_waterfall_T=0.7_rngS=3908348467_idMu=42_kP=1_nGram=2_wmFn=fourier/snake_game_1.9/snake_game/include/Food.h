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

/// @brief Represents food in the game
class Food {
 public:
  /// @brief Construct a new Food object
  Food();

  /// @brief Generate food at a random position on the map
  /// @param map Game map to generate food on
  void Generate(const Map& map);

  /// @brief Consume the food (e.g., remove it from the game)
  void Consume();

  /// @brief Check if food is currently active/visible
  /// @return True if food is active, false otherwise
  bool IsActive() const;

  /// @brief Get the food's position
  /// @return Position of the food
  Map::Position GetPosition() const;

  /// @brief Set the food's position
  /// @param position New position to set
  void SetPosition(const Map::Position& position);

 private:
  /// @brief Position of the food
  Map::Position position_;

  /// @brief Flag indicating if food is currently active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_