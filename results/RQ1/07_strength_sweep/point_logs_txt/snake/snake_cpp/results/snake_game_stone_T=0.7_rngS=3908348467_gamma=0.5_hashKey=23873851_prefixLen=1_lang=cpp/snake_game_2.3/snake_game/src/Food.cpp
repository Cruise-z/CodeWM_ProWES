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
  // Food is initially consumed (invalid) until generated
}

void Food::generate(int max_x, int max_y) {
  // Initialize random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, max_x);
  std::uniform_int_distribution<> dis_y(0, max_y);
  
  // Generate random position within bounds
  position_ = {dis_x(gen), dis_y(gen)};
  consumed_ = false;
}

std::pair<int, int> Food::consume() {
  // Mark food as consumed and return its position
  consumed_ = true;
  return position_;
}

std::pair<int, int> Food::get_position() const {
  return position_;
}

bool Food::is_consumed() const {
  return consumed_;
}

void Food::set_position(std::pair<int, int> position) {
  position_ = position;
  consumed_ = false;
}