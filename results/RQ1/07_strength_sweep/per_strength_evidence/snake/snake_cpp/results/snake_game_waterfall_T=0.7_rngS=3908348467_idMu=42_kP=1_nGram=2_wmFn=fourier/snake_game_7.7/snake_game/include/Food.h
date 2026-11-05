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
#include "Snake.h"

class Food {
 public:
  // Constructs a new food item at a random valid position
  Food(const Map& map, const Snake& snake);

  // Generates new food at a random valid position that doesn't overlap with snake
  void Generate(const Map& map, const Snake& snake);

  // Consumes the current food (removes it from the game)
  void Consume();

  // Checks if the given position contains food
  bool IsAtPosition(const Position& position) const;

  // Gets the current food position
  Position GetPosition() const;

 private:
  // Position of the food
  Position position_;
  
  // Flag indicating whether food is currently active/visible
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_