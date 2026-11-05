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

Food::Food() : position_({0, 0}) {
  // Initialize food with default position
  // In a real implementation, this might be set to a random position
}

void Food::Generate(const Map& map) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // Generate random position
  int x = dis_x(gen);
  int y = dis_y(gen);
  
  // Store the new position
  position_ = {x, y};
}

bool Food::IsConsumed(const Snake& snake) const {
  // Get the snake's head position
  Position snake_head = snake.GetHeadPosition();
  
  // Check if the food position matches the snake's head position
  return position_.first == snake_head.x && position_.second == snake_head.y;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}