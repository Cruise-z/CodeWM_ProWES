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

Food::Food() : position_({0, 0}) {}

void Food::Generate(const Snake& snake) {
  // Simple random generation for demonstration
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 9);
  static std::uniform_int_distribution<> dis_y(0, 9);
  
  // Generate a new position that doesn't collide with snake
  bool valid_position = false;
  while (!valid_position) {
    position_.first = dis_x(gen);
    position_.second = dis_y(gen);
    
    // Check if the new position is not occupied by the snake
    valid_position = true;
    for (const auto& segment : snake.GetBody()) {
      if (segment.x == position_.first && segment.y == position_.second) {
        valid_position = false;
        break;
      }
    }
  }
}

bool Food::Consume(const Snake& snake) {
  // Check if snake head is at food position
  if (IsAtPosition(snake.GetHeadPosition())) {
    // Food is consumed, generate new food
    Generate(snake);
    return true;
  }
  return false;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsAtPosition(const std::pair<int, int>& pos) const {
  return position_.first == pos.first && position_.second == pos.second;
}

void Food::SetPosition(const std::pair<int, int>& pos) {
  position_ = pos;
}