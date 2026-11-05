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

// Initialize static random number generator
std::mt19937 Food::rng_(std::random_device{}());

Food::Food(int map_width, int map_height)
    : position_{0, 0}, 
      consumed_(true),  // Start as consumed so it gets generated on first use
      rng_(rng_) {
  // Validate map dimensions
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // Generate initial food position
  Generate({}, map_width, map_height);
}

void Food::Generate(const std::vector<Point>& snake_positions, 
                    int map_width, 
                    int map_height) {
  // Validate inputs
  if (map_width <= 0 || map_height <= 0) {
    throw std::invalid_argument("Map dimensions must be positive");
  }
  
  // If no snake positions provided, we can place food anywhere
  if (snake_positions.empty()) {
    std::uniform_int_distribution<int> x_dist(0, map_width - 1);
    std::uniform_int_distribution<int> y_dist(0, map_height - 1);
    
    position_.x = x_dist(rng_);
    position_.y = y_dist(rng_);
    consumed_ = false;
    return;
  }
  
  // Try to find a valid position that isn't occupied by the snake
  const int max_attempts = map_width * map_height;
  for (int attempt = 0; attempt < max_attempts; ++attempt) {
    std::uniform_int_distribution<int> x_dist(0, map_width - 1);
    std::uniform_int_distribution<int> y_dist(0, map_height - 1);
    
    Point candidate_pos{x_dist(rng_), y_dist(rng_)};
    
    // Check if this position is already occupied by snake
    auto it = std::find(snake_positions.begin(), snake_positions.end(), candidate_pos);
    if (it == snake_positions.end()) {
      // Found a valid position
      position_ = candidate_pos;
      consumed_ = false;
      return;
    }
  }
  
  // If we couldn't find a valid position, fall back to generating at a random position
  // This shouldn't happen in normal circumstances with reasonable map sizes
  std::uniform_int_distribution<int> x_dist(0, map_width - 1);
  std::uniform_int_distribution<int> y_dist(0, map_height - 1);
  
  position_.x = x_dist(rng_);
  position_.y = y_dist(rng_);
  consumed_ = false;
}

Point Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}

void Food::Consume() {
  consumed_ = true;
}