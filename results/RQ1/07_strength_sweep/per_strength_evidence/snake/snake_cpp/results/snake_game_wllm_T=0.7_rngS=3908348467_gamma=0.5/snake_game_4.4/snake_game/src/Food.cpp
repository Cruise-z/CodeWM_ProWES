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

Food::Food() : position_(0, 0), consumed_(true), rng_(std::random_device{}()) {}

Food::Food(const Position& position)
    : position_(position), consumed_(false), rng_(std::random_device{}()) {}

void Food::generate(const Snake& snake, int map_width, int map_height) {
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }

  // Generate a random position until we find one not occupied by the snake
  std::uniform_int_distribution<int> x_dist(0, map_width - 1);
  std::uniform_int_distribution<int> y_dist(0, map_height - 1);
  
  Position new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = Position(x_dist(rng_), y_dist(rng_));
    
    // Check if this position is occupied by the snake
    auto snake_body = snake.get_body();
    valid_position = std::find(snake_body.begin(), snake_body.end(), new_position) == snake_body.end();
  }
  
  position_ = new_position;
  consumed_ = false;
}

void Food::consume() {
  consumed_ = true;
}

bool Food::is_consumed() const {
  return consumed_;
}

Position Food::get_position() const {
  return position_;
}