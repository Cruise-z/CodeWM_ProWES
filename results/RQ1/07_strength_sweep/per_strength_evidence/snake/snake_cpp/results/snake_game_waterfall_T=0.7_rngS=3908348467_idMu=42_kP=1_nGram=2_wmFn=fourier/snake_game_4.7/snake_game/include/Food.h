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

class Food {
 public:
  // Default constructor
  Food();

  // Constructor that initializes food at a specific position
  explicit Food(const Position& position);

  // Deleted copy constructor and assignment operator to prevent copying
  Food(const Food&) = delete;
  Food& operator=(const Food&) = delete;

  // Generate food at a random position on the map
  void Generate(const Map& map);

  // Consume the food (e.g., remove it from the map)
  void Consume();

  // Get the current position of the food
  Position GetPosition() const;

  // Check if food is currently active (not consumed)
  bool IsAlive() const;

 private:
  // Position of the food
  Position position_;

  // Flag indicating whether the food is alive (not consumed)
  bool is_alive_;
};

#endif  // INCLUDE_FOOD_H_