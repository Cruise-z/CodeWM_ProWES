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

Food::Food(const Position& position)
    : position_(position), consumed_(false) {}

void Food::Generate(const Snake& snake, const Position& map_size) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_size.x - 1);
  std::uniform_int_distribution<> dis_y(0, map_size.y - 1);
  
  // Keep generating until we find a position not occupied by the snake
  Position new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = Position(dis_x(gen), dis_y(gen));
    valid_position = true;
    
    // Check if the new position overlaps with any snake segment
    for (const auto& segment : snake.GetPositions()) {
      if (segment.x == new_position.x && segment.y == new_position.y) {
        valid_position = false;
        break;
      }
    }
  }
  
  // Set the new position and mark as not consumed
  position_ = new_position;
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}

Position Food::GetPosition() const {
  return position_;
}