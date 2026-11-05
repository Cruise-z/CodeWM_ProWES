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

namespace snake_game {

/// @brief Represents food in the game that snake can consume
class Food {
 public:
  /// @brief Position type alias
  using Position = std::pair<int, int>;

  /// @brief Construct a new Food object at a random position
  Food();

  /// @brief Generate new food at a random position within the map boundaries
  /// @param map_width Width of the game map
  /// @param map_height Height of the game map
  void generate(int map_width, int map_height);

  /// @brief Consume the food (typically called when snake eats it)
  void consume();

  /// @brief Check if food is currently available
  /// @return true if food exists, false otherwise
  bool is_available() const;

  /// @brief Get the food's position
  /// @return Current food position
  Position get_position() const;

  /// @brief Set the food's position
  /// @param pos New food position
  void set_position(const Position& pos);

 private:
  /// @brief Food position
  Position position_;

  /// @brief Flag indicating if food is available
  bool available_;
};

}  // namespace snake_game

#endif  // INCLUDE_FOOD_H_