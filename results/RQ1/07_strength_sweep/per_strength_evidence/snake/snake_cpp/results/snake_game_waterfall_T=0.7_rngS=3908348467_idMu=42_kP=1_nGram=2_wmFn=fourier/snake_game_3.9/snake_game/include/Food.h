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

// Forward declaration to avoid circular dependency
class Map;

class Food {
 public:
  // Constructor initializes food at a random position
  Food();

  // Generate new food at a random valid position on the map
  void Generate(const Map& map);

  // Consume the food, returning true if food was consumed
  bool Consume();

  // Get the current position of the food
  std::pair<int, int> GetPosition() const;

  // Check if food is currently active (has not been consumed)
  bool IsAvailable() const;

 private:
  // Position of the food
  std::pair<int, int> position_;

  // Flag indicating whether food is available for consumption
  bool is_available_;
};

#endif  // INCLUDE_FOOD_H_