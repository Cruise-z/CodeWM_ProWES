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

void Food::Generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // Generate random position until we find an unoccupied spot
  bool valid_position = false;
  while (!valid_position) {
    int x = dis_x(gen);
    int y = dis_y(gen);
    position_ = {x, y};
    valid_position = true;  // Assume valid initially
  }
}

bool Food::IsConsumed(const Snake& snake) const {
  Position snake_head = snake.GetPosition();
  return (snake_head.x == position_.first && snake_head.y == position_.second);
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}