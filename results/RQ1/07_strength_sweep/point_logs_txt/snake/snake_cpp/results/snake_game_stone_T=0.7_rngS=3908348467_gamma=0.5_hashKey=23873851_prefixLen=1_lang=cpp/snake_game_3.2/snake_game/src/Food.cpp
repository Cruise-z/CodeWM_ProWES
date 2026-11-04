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

Food::Food() : active_(true) {
  // Initialize with a default position
  position_ = {0, 0};
}

void Food::generate(const Snake& snake) {
  // Simple random generation for demonstration
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  // Generate a new position that doesn't overlap with snake
  bool valid_position = false;
  while (!valid_position) {
    position_ = {dis_x(gen), dis_y(gen)};
    valid_position = true;
    
    // Check if generated position overlaps with snake
    for (const auto& segment : snake.get_body()) {
      if (segment == position_) {
        valid_position = false;
        break;
      }
    }
  }
  
  active_ = true;
}

void Food::consume() {
  active_ = false;
}

void Food::set_position(const Position& pos) {
  position_ = pos;
}

Position Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return active_;
}