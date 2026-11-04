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

namespace snake_game {

Food::Food()
    : position_({-1, -1}) {}  // Initialize to invalid position

void Food::Generate(const std::vector<std::pair<int, int>>& snake_segments) {
  // Simple random generation with collision avoidance
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_row(0, 19);  // Assuming map size is 20x20
  static std::uniform_int_distribution<> dis_col(0, 19);
  
  bool valid_position = false;
  std::pair<int, int> new_position;
  
  // Keep generating until we find a valid position not occupied by snake
  while (!valid_position) {
    new_position = {dis_row(gen), dis_col(gen)};
    valid_position = true;
    
    // Check against all snake segments
    for (const auto& segment : snake_segments) {
      if (segment == new_position) {
        valid_position = false;
        break;
      }
    }
  }
  
  position_ = new_position;
}

bool Food::IsConsumed(const std::pair<int, int>& snake_head_position) const {
  return position_ == snake_head_position;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

void Food::Reset() {
  position_ = {-1, -1};  // Reset to invalid position
}

}  // namespace snake_game