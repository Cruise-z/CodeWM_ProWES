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
#include <stdexcept>

Food::Food() : position_(0, 0), is_consumed_(true), rng_(std::random_device{}()) {}

void Food::Generate(const Snake& snake) {
  // Initialize random number generators
  std::uniform_int_distribution<int> x_dist(0, 19);  // Assuming 20x20 map
  std::uniform_int_distribution<int> y_dist(0, 19);
  
  // Keep generating until we find a non-overlapping position
  bool valid_position = false;
  while (!valid_position) {
    position_ = Point(x_dist(rng_), y_dist(rng_));
    
    // Check if the new position overlaps with any snake segment
    valid_position = true;
    for (const auto& segment : snake.GetSegments()) {
      if (segment.x == position_.x && segment.y == position_.y) {
        valid_position = false;
        break;
      }
    }
  }
  
  is_consumed_ = false;
}

Point Food::Consume() {
  if (!is_consumed_) {
    is_consumed_ = true;
    return position_;
  }
  
  // Return invalid position if already consumed
  return Point(-1, -1);
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return is_consumed_;
}