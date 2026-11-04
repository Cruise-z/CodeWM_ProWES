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
#include <algorithm>
#include <iostream>

Food::Food()
    : position_{0, 0},
      rng_(std::random_device{}()),
      dist_x_(0, 9),  // Assuming default map width is 10
      dist_y_(0, 9) {} // Assuming default map height is 10

Position Food::Generate(const Map& map, const Snake& snake) {
  // Generate a random position until we find one that doesn't collide with the snake
  Position new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position.x = dist_x_(rng_);
    new_position.y = dist_y_(rng_);
    
    // Check if the new position is not occupied by the snake
    valid_position = std::none_of(
        snake.GetBody().begin(), 
        snake.GetBody().end(),
        [&new_position](const Position& pos) {
          return pos.x == new_position.x && pos.y == new_position.y;
        });
  }
  
  position_ = new_position;
  return position_;
}

Position Food::Consume() {
  // Return the position of the food before consuming it
  Position consumed_position = position_;
  
  // Set position to invalid value to indicate food is consumed
  position_ = {-1, -1};
  
  return consumed_position;
}

Position Food::GetPosition() const {
  return position_;
}