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

namespace snake_game {

Food::Food()
    : position_(0, 0),
      active_(false) {}

void Food::generate(const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
  static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
  
  // Generate a new position until it doesn't overlap with snake
  Point new_position;
  bool valid_position = false;
  
  do {
    new_position = Point(dis_x(gen), dis_y(gen));
    valid_position = true;
    
    // Check if the new position overlaps with any snake segment
    for (const auto& segment : snake.get_body()) {
      if (segment.x == new_position.x && segment.y == new_position.y) {
        valid_position = false;
        break;
      }
    }
  } while (!valid_position);
  
  // Set the new position and activate the food
  position_ = new_position;
  active_ = true;
}

void Food::consume() {
  // Deactivate the food when consumed
  active_ = false;
}

void Food::set_position(const Point& pos) {
  position_ = pos;
  active_ = true;
}

Point Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return active_;
}

}  // namespace snake_game