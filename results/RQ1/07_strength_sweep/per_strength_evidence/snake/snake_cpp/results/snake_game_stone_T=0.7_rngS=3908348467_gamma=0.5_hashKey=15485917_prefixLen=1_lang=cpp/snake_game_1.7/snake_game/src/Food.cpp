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

void Food::Generate(const Snake& snake, const Point& map_size) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_size.x - 1);
  std::uniform_int_distribution<> dis_y(0, map_size.y - 1);
  
  // Keep generating new positions until we find one that's not on the snake
  Point new_position(dis_x(gen), dis_y(gen));
  
  // Check if the new position is occupied by the snake
  bool on_snake = false;
  for (const auto& segment : snake.GetSegments()) {
    if (segment.x == new_position.x && segment.y == new_position.y) {
      on_snake = true;
      break;
    }
  }
  
  // If the position is on the snake, keep trying
  while (on_snake) {
    new_position.x = dis_x(gen);
    new_position.y = dis_y(gen);
    
    on_snake = false;
    for (const auto& segment : snake.GetSegments()) {
      if (segment.x == new_position.x && segment.y == new_position.y) {
        on_snake = true;
        break;
      }
    }
  }
  
  // Set the new food position
  position_ = new_position;
}

Point Food::Consume() {
  // Return the position where food was consumed
  return position_;
}

Point Food::GetPosition() const {
  return position_;
}