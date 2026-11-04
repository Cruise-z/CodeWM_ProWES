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
#include <cstdint>

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance at the given position
  /// @param position Position of the food
  explicit Food(const Position& position);

  /// @brief Generates new food at a random position
  /// @param snake Snake object to avoid placing food on top of
  /// @param map_size Size of the game map
  void Generate(const Snake& snake, const Position& map_size);

  /// @brief Consumes the food, making it disappear
  void Consume();

  /// @brief Checks if the food has been consumed
  /// @return True if food is consumed, false otherwise
  bool IsConsumed() const;

  /// @brief Gets the position of the food
  /// @return Position of the food
  Position GetPosition() const;

 private:
  /// @brief Position of the food
  Position position_;

  /// @brief Flag indicating whether the food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_