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

Food::Food() : position_({0, 0}), active_(false) {}

void Food::generate() {
  // Generate a random position for the food
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(0, 19); // Assuming a 20x20 map

  position_ = {dis(gen), dis(gen)};
  active_ = true;
}

void Food::consume() {
  // Mark food as consumed
  active_ = false;
}

void Food::set_position(const std::pair<int, int>& pos) {
  position_ = pos;
}

std::pair<int, int> Food::get_position() const {
  return position_;
}

bool Food::is_active() const {
  return active_;
}