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

/// @brief Represents a 2D position
using Position = std::pair<int, int>;

/// @brief Food entity class
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();

  /// @brief Generates new food at a random position
  /// @return The position where food was generated
  Position Generate();

  /// @brief Consumes the current food
  /// @return True if food was consumed, false otherwise
  bool Consume();

  /// @brief Gets the current food position
  /// @return The position of the food, or (-1, -1) if no food exists
  Position GetPosition() const;

 private:
  /// @brief The current food position
  Position position_;

  /// @brief Flag indicating if food is currently present
  bool is_active_;

  /// @brief Random number generator for food placement
  std::mt19937 rng_;

  /// @brief Uniform distribution for generating random positions
  std::uniform_int_distribution<int> dist_x_;
  std::uniform_int_distribution<int> dist_y_;
};

#endif  // INCLUDE_FOOD_H_