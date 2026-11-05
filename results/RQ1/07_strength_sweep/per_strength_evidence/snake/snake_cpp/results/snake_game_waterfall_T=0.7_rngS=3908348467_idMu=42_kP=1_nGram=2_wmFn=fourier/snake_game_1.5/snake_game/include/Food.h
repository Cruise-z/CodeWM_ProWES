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

/// @brief Food entity class
class Food {
 public:
  /// @brief Construct a new Food object
  Food();

  /// @brief Generate food at a random position on the map
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  /// @param snake Reference to the snake to avoid placing food on snake
  void Generate(int map_width, int map_height, const Snake& snake);

  /// @brief Consume the food (e.g., remove it from the game)
  void Consume();

  /// @brief Get the current position of the food
  std::pair<int, int> GetPosition() const;

  /// @brief Set the position of the food
  void SetPosition(const std::pair<int, int>& position);

  /// @brief Check if food is currently active (not consumed)
  bool IsActive() const;

 private:
  /// @brief Position of the food
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food is active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_