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

#include "Snake.h"
#include <utility>

class Food {
 public:
  // Constructor initializes food at a random position
  Food();
  
  // Generate new food position
  void Generate(const Snake& snake);
  
  // Consume food (returns true if successfully consumed)
  bool Consume(const Snake& snake);
  
  // Get current food position
  std::pair<int, int> GetPosition() const;
  
  // Check if food exists at given position
  bool IsAtPosition(const std::pair<int, int>& pos) const;
  
  // Set food position (for testing purposes)
  void SetPosition(const std::pair<int, int>& pos);

 private:
  // Food position
  std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_