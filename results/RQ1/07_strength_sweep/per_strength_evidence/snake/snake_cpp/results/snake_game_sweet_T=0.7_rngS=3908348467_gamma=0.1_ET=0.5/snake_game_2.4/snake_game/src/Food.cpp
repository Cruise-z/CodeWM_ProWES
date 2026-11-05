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

void Food::generate() {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
  static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
  
  // Generate random position within map boundaries
  position_ = {dis_x(gen), dis_y(gen)};
  
  // Mark food as active
  active_ = true;
}

void Food::consume() {
  // Mark food as inactive when consumed
  active_ = false;
}

void Food::SetPosition(const std::pair<int, int>& position) {
  position_ = position;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}

bool Food::IsActive() const {
  return active_;
}