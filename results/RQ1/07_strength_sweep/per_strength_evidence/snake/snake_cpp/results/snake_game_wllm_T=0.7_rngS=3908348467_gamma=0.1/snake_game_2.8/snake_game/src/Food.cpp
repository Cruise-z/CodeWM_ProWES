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

Food::Food()
    : position_{0, 0},
      consumed_(true),  // Initially mark as consumed so Generate will place it
      rng_(std::random_device{}()) {
}

void Food::Generate(const Snake& snake, const Point& map_size) {
  if (!consumed_) {
    // Food already exists, no need to generate a new one
    return;
  }

  // Create a list of all possible positions
  std::vector<Point> possible_positions;
  for (uint32_t x = 0; x < map_size.x; ++x) {
    for (uint32_t y = 0; y < map_size.y; ++y) {
      possible_positions.push_back({static_cast<int32_t>(x), static_cast<int32_t>(y)});
    }
  }

  // Remove positions occupied by the snake
  const auto& snake_body = snake.GetBody();
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake_body](const Point& pos) {
                       return std::find(snake_body.begin(), snake_body.end(), pos) != snake_body.end();
                     }),
      possible_positions.end());

  if (possible_positions.empty()) {
    // No valid positions left - this might happen in a very small map with a long snake
    throw std::runtime_error("No valid position available for food generation");
  }

  // Pick a random position from remaining valid positions
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
  consumed_ = false;
}

Point Food::Consume() {
  if (consumed_) {
    // Return invalid position if already consumed
    return {-1, -1};
  }
  
  Point consumed_pos = position_;
  consumed_ = true;
  return consumed_pos;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}