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
#include <cassert>

Food::Food()
    : position_(0, 0),
      consumed_(true),  // Initially consumed
      rng_(std::random_device{}()) {}

void Food::Generate(const Snake& snake, int16_t map_width, int16_t map_height) {
  // Create a set of all snake positions for quick lookup
  std::set<Point> snake_positions;
  for (const auto& segment : snake.GetBody()) {
    snake_positions.insert(segment);
  }
  
  // Generate a random position until we find one not occupied by the snake
  std::uniform_int_distribution<int16_t> x_dist(0, map_width - 1);
  std::uniform_int_distribution<int16_t> y_dist(0, map_height - 1);
  
  Point new_position;
  bool valid_position = false;
  
  do {
    new_position = Point(x_dist(rng_), y_dist(rng_));
    // Check if this position is already occupied by the snake
    valid_position = snake_positions.find(new_position) == snake_positions.end();
  } while (!valid_position);
  
  position_ = new_position;
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}

Point Food::GetPosition() const {
  return position_;
}