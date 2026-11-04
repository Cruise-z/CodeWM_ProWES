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
  // Constructor initializes food at a random position
  Food();

  // Generate food at a random position on the map
  void Generate(const Map& map);

  // Consume the food (e.g., remove it from the map)
  void Consume();

  // Get the position of the food
  Position GetPosition() const;

  // Check if food is currently active/visible
  bool IsAvailable() const;

  // Set the position of the food
  void SetPosition(int x, int y);

 private:
  // Position of the food
  Position position_;
  
  // Flag indicating whether food is available
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_