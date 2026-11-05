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

Food::Food() : position_{0, 0} {}

void Food::generate(const Map& map, const Snake& snake) {
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
  
  Position new_position;
  bool valid_position = false;
  
  // Keep generating positions until we find one that's not occupied by the snake
  while (!valid_position) {
    new_position = {x_dist(gen), y_dist(gen)};
    valid_position = true;
    
    // Check if position is occupied by snake body
    for (const auto& segment : snake.getBody()) {
      if (segment == new_position) {
        valid_position = false;
        break;
      }
    }
    
    // If position is at snake head, also invalid
    if (snake.getHeadPosition() == new_position) {
      valid_position = false;
    }
    
    // If position is outside map boundaries, invalid
    if (!map.isValidPosition(new_position)) {
      valid_position = false;
    }
  }
  
  position_ = new_position;
}

Position Food::consume() {
  Position consumed_position = position_;
  // Reset position to invalid state after consumption
  position_ = {-1, -1};
  return consumed_position;
}

Position Food::getPosition() const {
  return position_;
}

bool Food::isAtPosition(const Position& position) const {
  return position_ == position;
}