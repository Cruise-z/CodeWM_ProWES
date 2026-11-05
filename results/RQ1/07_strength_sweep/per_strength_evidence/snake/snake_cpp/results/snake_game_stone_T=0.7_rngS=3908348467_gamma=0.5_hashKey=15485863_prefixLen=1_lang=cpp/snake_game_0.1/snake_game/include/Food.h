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
#include <utility>

/// @brief Food entity class representing the food item in the game
class Food {
 public:
  /// @brief Constructs a new Food instance
  Food();
  
  /// @brief Generates food at a random valid position on the map
  /// @param map Reference to the game map where food will be generated
  void Generate(const Map& map);
  
  /// @brief Consumes the food (e.g., removes it from the game)
  void Consume();
  
  /// @brief Gets the position of the food
  /// @return Position of the food
  std::pair<int, int> GetPosition() const;
  
  /// @brief Checks if food is currently active (exists in the game)
  /// @return True if food exists, false otherwise
  bool IsActive() const;

 private:
  /// @brief Position of the food on the map
  std::pair<int, int> position_;
  
  /// @brief Flag indicating whether food is currently active
  bool active_;
};

#endif  // INCLUDE_FOOD_H_