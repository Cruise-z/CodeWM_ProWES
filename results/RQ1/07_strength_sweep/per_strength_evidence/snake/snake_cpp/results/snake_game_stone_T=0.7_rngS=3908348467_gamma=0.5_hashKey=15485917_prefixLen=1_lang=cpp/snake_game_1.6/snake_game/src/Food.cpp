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

#include "Food.h"
#include <random>

Food::Food(const Point& position) : position_(position) {}

void Food::Generate(const Snake& snake, int map_width, int map_height) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map_width - 1);
  std::uniform_int_distribution<> y_dist(0, map_height - 1);
  
  // Keep generating new positions until we find one not occupied by the snake
  Point new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = Point(x_dist(gen), y_dist(gen));
    valid_position = true;
    
    // Check if the new position overlaps with any snake segment
    for (const auto& segment : snake.GetBody()) {
      if (segment.x == new_position.x && segment.y == new_position.y) {
        valid_position = false;
        break;
      }
    }
  }
  
  position_ = new_position;
}

Point Food::Consume() {
  // Return the position where food was consumed
  return position_;
}

Point Food::GetPosition() const {
  return position_;
}