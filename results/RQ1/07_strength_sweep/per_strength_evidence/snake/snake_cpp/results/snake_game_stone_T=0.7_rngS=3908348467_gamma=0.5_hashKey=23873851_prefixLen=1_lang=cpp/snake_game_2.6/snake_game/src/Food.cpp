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

Food::Food() : position_(0, 0), is_consumed_(true) {}

Food::Food(const Position& position) 
    : position_(position), is_consumed_(false) {}

void Food::Generate(const Map& map, const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // Keep generating new positions until we find one that doesn't overlap with snake
  Position new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = Position(dis_x(gen), dis_y(gen));
    
    // Check if the position is not occupied by the snake
    valid_position = !snake.GetSegments().empty() && 
                     !map.IsSnakeOccupied({new_position.x, new_position.y});
  }
  
  position_ = new_position;
  is_consumed_ = false;
}

void Food::Consume() {
  is_consumed_ = true;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return is_consumed_;
}