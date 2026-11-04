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

/// @brief Represents the food entity in the game
class Food {
 public:
  /// @brief Constructs a new Food instance at a random position
  Food();

  /// @brief Generates new food at a random position on the map
  void generate();

  /// @brief Consumes the food, returning its position
  /// @return The position where the food was consumed
  std::pair<int, int> consume();

  /// @brief Gets the current position of the food
  /// @return The coordinates of the food as a pair
  std::pair<int, int> get_position() const;

  /// @brief Sets the position of the food
  /// @param position The new food position as a pair
  void set_position(std::pair<int, int> position);

 private:
  /// @brief The current position of the food
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_