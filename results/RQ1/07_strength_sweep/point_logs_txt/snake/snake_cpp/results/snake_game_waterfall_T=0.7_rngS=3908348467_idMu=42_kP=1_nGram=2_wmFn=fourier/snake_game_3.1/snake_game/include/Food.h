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

class Food {
 public:
  // Default constructor
  Food();
  
  // Deleted copy constructor and assignment operator
  Food(const Food&) = delete;
  Food& operator=(const Food&) = delete;
  
  // Generate food at a random position on the map
  void Generate(const Map& map);
  
  // Consume the food (reset its position)
  void Consume();
  
  // Get the current position of the food
  Point GetPosition() const;
  
  // Check if food is currently positioned
  bool IsPositioned() const;

 private:
  // Position of the food
  Point position_;
  
  // Flag indicating whether food is currently positioned on the map
  bool positioned_;
  
  // Random number generator for food placement
  std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_