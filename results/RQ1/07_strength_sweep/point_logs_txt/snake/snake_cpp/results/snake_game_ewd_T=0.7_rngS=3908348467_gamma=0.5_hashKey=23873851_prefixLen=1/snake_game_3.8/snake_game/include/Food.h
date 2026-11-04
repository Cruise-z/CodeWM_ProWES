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

  /// @brief Construct a new Food object with default position
  Food();

  /// @brief Generate new food at a random position
  /// @param boundaries_min Minimum boundary coordinates
  /// @param boundaries_max Maximum boundary coordinates
  void generate(const Position& boundaries_min, const Position& boundaries_max);

  /// @brief Consume the food (typically called when snake eats it)
  void consume();

  /// @brief Set the food's current position
  /// @param position New position to set
  void set_position(const Position& position);

  /// @brief Get the food's current position
  /// @return Current position of the food
  Position get_position() const;

  /// @brief Check if food is currently active/visible
  /// @return True if food exists, false otherwise
  bool is_active() const;

 private:
  /// @brief Current position of the food
  Position position_;

  /// @brief Flag indicating whether food is currently active/visible
  bool active_;
};

}  // namespace snake_game

#endif  // INCLUDE_FOOD_H_