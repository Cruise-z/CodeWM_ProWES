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

#include <random>
#include <utility>

/// @brief Represents food item in the game
class Food {
 public:
  /// @brief Construct a new Food object
  Food();

  /// @brief Generate food at a random position on the map
  /// @param max_x Maximum x coordinate
  /// @param max_y Maximum y coordinate
  void Generate(int max_x, int max_y);

  /// @brief Consume the food (e.g., when snake eats it)
  void Consume();

  /// @brief Check if food is currently active/visible
  /// @return True if food is active, false otherwise
  bool IsConsumed() const;

  /// @brief Get the food position
  /// @return Pair of (x, y) coordinates
  std::pair<int, int> GetPosition() const;

  /// @brief Set the food position
  /// @param x X coordinate
  /// @param y Y coordinate
  void SetPosition(int x, int y);

 private:
  /// @brief Food position as (x, y) coordinates
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food is consumed
  bool is_consumed_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_