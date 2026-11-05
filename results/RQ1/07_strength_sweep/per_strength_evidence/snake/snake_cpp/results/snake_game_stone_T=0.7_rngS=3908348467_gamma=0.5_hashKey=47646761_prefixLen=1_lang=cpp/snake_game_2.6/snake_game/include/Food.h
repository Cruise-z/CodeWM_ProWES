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
  /// @brief Constructs a new Food instance at a random location
  Food();

  /// @brief Generates new food at a random location on the map
  void Generate();

  /// @brief Consumes the food, returning its position
  /// @return The position where the food was consumed
  std::pair<int, int> Consume();

  /// @brief Gets the current position of the food
  /// @return The (x, y) coordinates of the food
  std::pair<int, int> GetPosition() const;

 private:
  /// @brief The current position of the food
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_