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

  /// @brief Generates new food at a random position
  /// @param max_x Maximum x coordinate for food placement
  /// @param max_y Maximum y coordinate for food placement
  void Generate(int max_x, int max_y);

  /// @brief Consumes the food, returning its position
  /// @return The position of the consumed food
  std::pair<int, int> Consume();

  /// @brief Checks if food has been consumed
  /// @return True if food is available, false otherwise
  bool IsAvailable() const;

  /// @brief Gets the current position of the food
  /// @return The position of the food as (x, y) pair
  std::pair<int, int> GetPosition() const;

 private:
  /// @brief The position of the food, or invalid if not available
  std::pair<int, int> position_;

  /// @brief Flag indicating whether food is currently available
  bool available_;
};

#endif  // INCLUDE_FOOD_H_