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

Food::Food() : consumed_(true) {
  // Food is initially marked as consumed until generated
}

void Food::Generate(const Map& map, const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Get map dimensions
  auto dimensions = map.GetDimensions();
  
  // Create a set of all possible positions
  std::vector<Position> possible_positions;
  for (uint32_t x = 0; x < dimensions.width; ++x) {
    for (uint32_t y = 0; y < dimensions.height; ++y) {
      // Check if this position is occupied by the snake
      bool occupied = false;
      for (const auto& segment : snake.GetBody()) {
        if (segment.x == static_cast<int32_t>(x) && segment.y == static_cast<int32_t>(y)) {
          occupied = true;
          break;
        }
      }
      
      // If not occupied, add to possible positions
      if (!occupied) {
        possible_positions.push_back({static_cast<int32_t>(x), static_cast<int32_t>(y)});
      }
    }
  }
  
  // If there are no possible positions, we can't generate food
  if (possible_positions.empty()) {
    position_ = {0, 0};
    consumed_ = true;
    return;
  }
  
  // Choose a random position from possible positions
  std::uniform_int_distribution<size_t> dis(0, possible_positions.size() - 1);
  size_t index = dis(gen);
  position_ = possible_positions[index];
  consumed_ = false;
}

Position Food::Consume() {
  // Mark food as consumed
  consumed_ = true;
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}

Position Food::GetPosition() const {
  return position_;
}