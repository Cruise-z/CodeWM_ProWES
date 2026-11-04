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
#include <algorithm>

Food::Food(const Map& map) : consumed_(false) {
  generate(map, Snake({0, 0}));  // Generate at random position
}

Food::Food(const Position& position) 
    : position_(position), consumed_(false) {}

void Food::generate(const Map& map, const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> width_dist(0, map.get_width() - 1);
  std::uniform_int_distribution<> height_dist(0, map.get_height() - 1);
  
  // Keep generating until we find a non-overlapping position
  Position new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = {width_dist(gen), height_dist(gen)};
    
    // Check if this position overlaps with the snake
    bool overlaps_with_snake = std::any_of(
        snake.get_body().begin(),
        snake.get_body().end(),
        [&new_position](const Position& pos) {
          return pos == new_position;
        });
    
    // Check if this position is within map bounds
    valid_position = !overlaps_with_snake && map.is_within_bounds(new_position);
  }
  
  position_ = new_position;
  consumed_ = false;
}

Position Food::get_position() const {
  return position_;
}

bool Food::is_consumed() const {
  return consumed_;
}

void Food::consume() {
  consumed_ = true;
}