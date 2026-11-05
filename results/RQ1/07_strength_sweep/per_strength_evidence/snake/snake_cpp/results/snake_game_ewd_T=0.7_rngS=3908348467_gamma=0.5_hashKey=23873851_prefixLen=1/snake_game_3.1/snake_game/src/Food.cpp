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

Food::Food()
    : position_{0, 0},
      is_active_(false) {}

void Food::generate(const Snake& snake) {
  // Simple random generation - in a real implementation,
  // we'd want to ensure the food doesn't spawn on the snake
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  // Generate a new position until we find one not occupied by the snake
  // This is a simplified version - in practice, you might want to
  // optimize this or use a more sophisticated algorithm
  do {
    position_.first = dis_x(gen);
    position_.second = dis_y(gen);
  } while (snake.get_head_position() == position_);
  
  is_active_ = true;
}

void Food::consume() {
  is_active_ = false;
}

void Food::set_position(const Position& pos) {
  position_ = pos;
}

Position Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return is_active_;
}