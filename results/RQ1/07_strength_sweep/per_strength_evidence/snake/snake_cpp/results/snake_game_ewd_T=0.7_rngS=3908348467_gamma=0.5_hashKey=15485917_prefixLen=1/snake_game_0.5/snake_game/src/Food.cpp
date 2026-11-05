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
#include <random>

Food::Food()
    : position_({0, 0}), consumed_(true) {}

void Food::Generate(int map_width, int map_height, const std::vector<Point>& snake_positions) {
  // Create a random device and generator
  std::random_device rd;
  std::mt19937 gen(rd());
  std::uniform_int_distribution<> width_dist(0, map_width - 1);
  std::uniform_int_distribution<> height_dist(0, map_height - 1);
  
  // Keep generating new positions until we find one that doesn't collide with snake
  bool valid_position = false;
  while (!valid_position) {
    // Generate a random position
    position_ = {width_dist(gen), height_dist(gen)};
    
    // Check if this position collides with any snake segment
    valid_position = std::find_if(snake_positions.begin(), snake_positions.end(),
                                  [this](const Point& segment) {
                                    return segment == position_;
                                  }) == snake_positions.end();
  }
  
  // Mark food as not consumed
  consumed_ = false;
}

bool Food::IsConsumed() const {
  return consumed_;
}

void Food::Consume() {
  consumed_ = true;
}

Point Food::GetPosition() const {
  return position_;
}