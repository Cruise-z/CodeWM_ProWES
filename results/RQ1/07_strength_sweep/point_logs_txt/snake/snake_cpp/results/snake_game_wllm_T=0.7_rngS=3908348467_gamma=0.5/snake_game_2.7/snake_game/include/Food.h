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

#include <utility>
#include <random>

/// @brief Represents the food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position within the given dimensions
  /// @param width The width of the game map
  /// @param height The height of the game map
  void Generate(int width, int height);

  /// @brief Consumes the food, making it disappear
  void Consume();

  /// @brief Gets the current position of the food
  /// @return A pair representing (x, y) coordinates of the food
  std::pair<int, int> GetPosition() const;

  /// @brief Checks if the food is currently active (visible)
  /// @return True if the food is active, false otherwise
  bool IsActive() const;

 private:
  /// @brief The position of the food on the game map
  std::pair<int, int> position_;

  /// @brief Flag indicating whether the food is currently active
  bool is_active_;

  /// @brief Random number generator for food placement
  mutable std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_