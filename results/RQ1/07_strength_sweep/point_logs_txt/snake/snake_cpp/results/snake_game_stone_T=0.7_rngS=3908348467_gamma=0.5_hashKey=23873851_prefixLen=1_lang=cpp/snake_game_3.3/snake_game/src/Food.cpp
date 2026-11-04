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

Food::Food() : active_(false) {
  // Food is initially inactive
}

void Food::generate(const Snake& snake) {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19); // Assuming 20x20 grid
  
  // Generate a random position until we find one not occupied by the snake
  Position new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = {dis(gen), dis(gen)};
    valid_position = true;
    
    // Check if the generated position overlaps with any snake segment
    for (const auto& segment : snake.get_body()) {
      if (segment == new_position) {
        valid_position = false;
        break;
      }
    }
  }
  
  position_ = new_position;
  active_ = true;
}

void Food::consume() {
  active_ = false;
}

void Food::set_position(const Position& pos) {
  position_ = pos;
  active_ = true;
}

Position Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return active_;
}