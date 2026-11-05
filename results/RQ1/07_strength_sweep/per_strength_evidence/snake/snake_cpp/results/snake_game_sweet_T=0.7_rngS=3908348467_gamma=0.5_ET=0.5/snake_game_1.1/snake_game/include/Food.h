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

/// @brief Represents the food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position
  void Generate();

  /// @brief Consumes the food (removes it from the game)
  void Consume();

  /// @brief Gets the current position of the food
  /// @return Pair of (x, y) coordinates representing food position
  std::pair<int, int> GetPosition() const;

  /// @brief Sets the position of the food
  /// @param position The new position to set
  void SetPosition(std::pair<int, int> position);

 private:
  /// @brief Position of the food item
  std::pair<int, int> position_;
  
  /// @brief Flag indicating whether food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_