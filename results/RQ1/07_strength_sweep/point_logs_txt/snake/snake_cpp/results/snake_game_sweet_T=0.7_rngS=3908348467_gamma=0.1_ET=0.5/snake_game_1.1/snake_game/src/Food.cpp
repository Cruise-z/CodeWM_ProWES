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

Food::Food(const std::vector<int32_t>& position)
    : position_(position), consumed_(false) {
  if (position.size() != 2) {
    throw std::invalid_argument("Position must contain exactly 2 coordinates");
  }
}

void Food::Generate(int32_t map_width, int32_t map_height) {
  // Simple random number generation for food placement
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_width - 1);
  std::uniform_int_distribution<> dis_y(0, map_height - 1);
  
  position_[0] = dis_x(gen);
  position_[1] = dis_y(gen);
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

const std::vector<int32_t>& Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}