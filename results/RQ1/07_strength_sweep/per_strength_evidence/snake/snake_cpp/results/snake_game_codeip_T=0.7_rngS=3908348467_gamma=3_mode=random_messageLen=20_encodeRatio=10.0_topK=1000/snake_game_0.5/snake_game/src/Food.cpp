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

Food::Food() {
  // Generate initial food position
  generate();
}

void Food::generate() {
  // Simple random generation - in a real game this might use a more sophisticated
  // algorithm to avoid placing food on snake or other obstacles
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 9);  // Assuming 10x10 grid for simplicity
  static std::uniform_int_distribution<> dis_y(0, 9);
  
  position_ = {dis_x(gen), dis_y(gen)};
}

void Food::consume() {
  // Mark food as consumed by setting it to an invalid position
  // In a real implementation, this might trigger regeneration
  position_ = {-1, -1};
}

std::pair<int, int> Food::get_position() const {
  return position_;
}

void Food::set_position(std::pair<int, int> position) {
  position_ = position;
}