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

Food::Food(const Position& position) 
    : position_(position), is_present_(true) {}

void Food::Generate(int map_width, int map_height) {
  // Initialize random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map_width - 1);
  std::uniform_int_distribution<> dis_y(0, map_height - 1);
  
  // Generate random position within map bounds
  position_ = {dis_x(gen), dis_y(gen)};
  is_present_ = true;
}

Food::Position Food::Consume() {
  if (!is_present_) {
    // Return invalid position if no food is present
    return {-1, -1};
  }
  
  // Store the position before marking as consumed
  Position consumed_position = position_;
  is_present_ = false;
  
  return consumed_position;
}

Food::Position Food::GetPosition() const {
  return position_;
}

bool Food::IsPresent() const {
  return is_present_;
}