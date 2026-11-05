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

/// @brief Represents the food entity in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates food at a random position on the map
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void generate(int map_width, int map_height);

  /// @brief Consumes the food, returning its position
  /// @return Position where the food was consumed
  std::vector<int> consume();

  /// @brief Gets the food's position
  /// @return Vector containing the food's position
  std::vector<int> getPosition() const;

  /// @brief Sets the food's position
  /// @param position New position for the food
  void setPosition(const std::vector<int>& position);

 private:
  /// @brief Position of the food
  std::vector<int> position_;
};

#endif  // INCLUDE_FOOD_H_