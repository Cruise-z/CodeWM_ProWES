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

#include <vector>

/// @brief Food entity class
class Food {
 public:
  /// @brief Construct a new Food object
  Food();

  /// @brief Generate food at a random position
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void Generate(int map_width, int map_height);

  /// @brief Consume the food (e.g., when snake eats it)
  void Consume();

  /// @brief Check if food is currently available
  /// @return True if food is available, false otherwise
  bool IsAvailable() const;

  /// @brief Get the food's position
  /// @return Position as a vector of two integers {x, y}
  std::vector<int> GetPosition() const;

  /// @brief Set the food's position
  /// @param position New position as a vector of two integers {x, y}
  void SetPosition(const std::vector<int>& position);

 private:
  /// @brief Current position of the food
  std::vector<int> position_;

  /// @brief Flag indicating whether food is currently available
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_