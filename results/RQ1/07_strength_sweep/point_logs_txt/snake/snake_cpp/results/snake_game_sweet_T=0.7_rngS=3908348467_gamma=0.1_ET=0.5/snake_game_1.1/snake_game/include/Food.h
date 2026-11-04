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
#include <cstdint>

/// @brief Represents food in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  /// @param position The initial position of the food
  explicit Food(const std::vector<int32_t>& position);

  /// @brief Generates new food at a random position
  /// @param map_width The width of the game map
  /// @param map_height The height of the game map
  void Generate(int32_t map_width, int32_t map_height);

  /// @brief Consumes the food (typically called when snake eats it)
  void Consume();

  /// @brief Gets the current position of the food
  /// @return Vector containing x and y coordinates
  const std::vector<int32_t>& GetPosition() const;

  /// @brief Checks if food is currently active (not consumed)
  /// @return True if food exists, false otherwise
  bool IsConsumed() const;

 private:
  /// @brief The position of the food
  std::vector<int32_t> position_;

  /// @brief Flag indicating if food has been consumed
  bool consumed_;
};

#endif  // INCLUDE_FOOD_H_