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

/// @brief Represents the food item in the game
class Food {
 public:
  /// @brief Construct a new Food object
  Food();

  /// @brief Generate new food at a random position on the map
  /// @param max_x Maximum x coordinate of the map
  /// @param max_y Maximum y coordinate of the map
  void Generate(int max_x, int max_y);

  /// @brief Consume the food (e.g., when snake eats it)
  void Consume();

  /// @brief Get the current position of the food
  /// @return The position as a std::pair<int, int>
  std::pair<int, int> GetPosition() const;

  /// @brief Check if food is currently available
  /// @return True if food is available, false otherwise
  bool IsAvailable() const;

  /// @brief Set the position of the food
  /// @param position The new food position
  void SetPosition(const std::pair<int, int>& position);

 private:
  /// @brief The position of the food
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food is currently available
  bool is_available_;
  
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_