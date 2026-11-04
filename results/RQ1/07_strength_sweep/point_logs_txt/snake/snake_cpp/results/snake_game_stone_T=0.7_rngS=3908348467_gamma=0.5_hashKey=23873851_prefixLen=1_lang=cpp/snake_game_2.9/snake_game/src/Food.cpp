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
#include "Map.h"
#include "Snake.h"
#include <random>

namespace snake_game {

Food::Food() : is_active_(false) {
  // Initialize with a default invalid position
  position_ = {0, 0};
}

void Food::generate(const Map& map, const Snake& snake) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  
  // Create distribution for valid positions
  std::uniform_int_distribution<> dis_x(0, map.get_width() - 1);
  std::uniform_int_distribution<> dis_y(0, map.get_height() - 1);
  
  Position new_position;
  bool valid_position = false;
  
  // Keep generating until we find a valid position
  while (!valid_position) {
    new_position = {dis_x(gen), dis_y(gen)};
    
    // Check if the position is not occupied by the snake
    valid_position = true;
    for (const auto& segment : snake.get_body()) {
      if (segment == new_position) {
        valid_position = false;
        break;
      }
    }
    
    // Also check if the position is within map boundaries
    if (map.check_collision(new_position)) {
      valid_position = false;
    }
  }
  
  // Set the generated position and activate the food
  position_ = new_position;
  is_active_ = true;
}

void Food::consume() {
  // Mark food as inactive when consumed
  is_active_ = false;
}

Food::Position Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return is_active_;
}

void Food::set_position(const Position& position) {
  position_ = position;
}

}  // namespace snake_game