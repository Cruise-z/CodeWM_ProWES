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
    : position_({0, 0}),
      active_(false) {}

void Food::generate() {
  // Generate a random position for the food
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
  static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
  
  position_ = {dis_x(gen), dis_y(gen)};
  active_ = true;
}

void Food::consume() {
  // Mark food as inactive when consumed
  active_ = false;
}

void Food::set_position(const Position& position) {
  position_ = position;
}

Position Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return active_;
}