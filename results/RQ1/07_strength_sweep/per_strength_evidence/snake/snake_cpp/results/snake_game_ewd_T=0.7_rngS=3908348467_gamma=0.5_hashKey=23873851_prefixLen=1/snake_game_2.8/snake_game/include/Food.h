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

namespace snake_game {

class Food {
 public:
  // Constructor initializes food at a random position
  Food();
  
  // Generate new food at a random position that doesn't overlap with snake
  void generate(const Snake& snake);
  
  // Consume the food (typically called when snake eats it)
  void consume();
  
  // Set the food's position (for testing purposes)
  void set_position(const Point& pos);
  
  // Get the food's current position
  Point get_position() const;
  
  // Check if food is currently active/visible
  bool is_active() const;

 private:
  // Position of the food
  Point position_;
  
  // Whether food is currently active/visible
  bool active_;
};

}  // namespace snake_game

#endif  // INCLUDE_FOOD_H_