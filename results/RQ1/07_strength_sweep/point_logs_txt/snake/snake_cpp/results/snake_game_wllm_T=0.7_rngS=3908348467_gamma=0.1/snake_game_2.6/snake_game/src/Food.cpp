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

void Food::generate(std::pair<int, int> snake_head_position,
                    const std::vector<std::pair<int, int>>& snake_body_positions) {
  // Simple random number generator for food placement
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  // Keep generating until we find a position not occupied by snake
  bool valid_position = false;
  while (!valid_position) {
    position_ = {dis_x(gen), dis_y(gen)};
    
    // Check if this position overlaps with snake
    valid_position = true;
    if (position_ == snake_head_position) {
      valid_position = false;
    } else {
      for (const auto& segment : snake_body_positions) {
        if (segment == position_) {
          valid_position = false;
          break;
        }
      }
    }
  }
  
  // Mark food as not consumed
  consumed_ = false;
}

void Food::consume() {
  consumed_ = true;
}

bool Food::is_consumed() const {
  return consumed_;
}

std::pair<int, int> Food::get_position() const {
  return position_;
}