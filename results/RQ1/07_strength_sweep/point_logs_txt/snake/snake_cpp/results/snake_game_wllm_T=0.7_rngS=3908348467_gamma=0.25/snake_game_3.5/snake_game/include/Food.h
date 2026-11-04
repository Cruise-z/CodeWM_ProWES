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

#include "Map.h"

/// @brief Food class representing the game's food item
class Food {
 public:
  /// @brief Constructor initializes food to an invalid position
  Food();

  /// @brief Generate food at the specified position
  /// @param position The position where food should be generated
  void Generate(Position position);

  /// @brief Consume the food if it exists
  /// @return True if food was consumed, false if no food exists
  bool Consume();

  /// @brief Get the current position of the food
  /// @return Position of the food, or invalid position if food doesn't exist
  Position GetPosition() const;

  /// @brief Check if food is currently available
  /// @return True if food exists, false otherwise
  bool IsAvailable() const;

 private:
  /// @brief Position of the food item
  Position position_;

  /// @brief Flag indicating whether food is currently available
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_