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

/// @brief Food entity class
class Food {
 public:
  /// @brief Construct a new Food object
  Food();

  /// @brief Generate food at a random valid position on the map
  /// @param map Game map to generate food on
  void generate(const Map& map);

  /// @brief Consume the food (typically called when snake eats it)
  void consume();

  /// @brief Get the position of the food
  /// @return Food position
  Position getPosition() const;

  /// @brief Set the position of the food
  /// @param position New food position
  void setPosition(const Position& position);

  /// @brief Check if food is currently available (not consumed)
  /// @return True if food exists, false otherwise
  bool isAvailable() const;

 private:
  /// @brief Position of the food
  Position position_;

  /// @brief Flag indicating if food is available
  bool available_;
};

#endif  // INCLUDE_FOOD_H_