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

Food::Food() : position_(kDefaultFoodX, kDefaultFoodY), consumed_(false) {}

void Food::generate(const std::pair<int, int>& snake_head,
                    const std::vector<std::pair<int, int>>& snake_body) {
  // Simple random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map size is 20x20
  static std::uniform_int_distribution<> dis_y(0, 19);

  // Keep generating new positions until we find one not occupied by the snake
  bool valid_position = false;
  while (!valid_position) {
    position_.first = dis_x(gen);
    position_.second = dis_y(gen);
    
    // Check if the new position overlaps with snake body
    valid_position = true;
    if (position_ == snake_head) {
      valid_position = false;
    } else {
      for (const auto& segment : snake_body) {
        if (position_ == segment) {
          valid_position = false;
          break;
        }
      }
    }
  }
  
  // Mark as not consumed
  consumed_ = false;
}

void Food::consume() {
  consumed_ = true;
}

const std::pair<int, int>& Food::get_position() const {
  return position_;
}

bool Food::is_consumed() const {
  return consumed_;
}