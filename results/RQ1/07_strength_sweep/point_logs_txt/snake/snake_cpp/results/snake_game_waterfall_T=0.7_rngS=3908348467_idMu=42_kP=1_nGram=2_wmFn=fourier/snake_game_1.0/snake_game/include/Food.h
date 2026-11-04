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
#include <random>

/// @brief Food entity class
class Food {
 public:
  /// @brief Construct a new Food object
  Food();
  
  /// @brief Generate food at a random position on the map
  void Generate();
  
  /// @brief Consume the food (typically called when snake eats it)
  void Consume();
  
  /// @brief Get the current position of the food
  /// @return Position of the food
  Position GetPosition() const;
  
  /// @brief Check if food is currently available
  /// @return True if food exists, false otherwise
  bool IsAvailable() const;

 private:
  /// @brief Position of the food
  Position position_;
  
  /// @brief Flag indicating whether food is available
  bool is_available_;
  
  /// @brief Random number generator for food placement
  std::mt19937 rng_;
  
  /// @brief Uniform distribution for generating random positions
  std::uniform_int_distribution<int> dist_x_;
  std::uniform_int_distribution<int> dist_y_;
};

#endif  // INCLUDE_FOOD_H_