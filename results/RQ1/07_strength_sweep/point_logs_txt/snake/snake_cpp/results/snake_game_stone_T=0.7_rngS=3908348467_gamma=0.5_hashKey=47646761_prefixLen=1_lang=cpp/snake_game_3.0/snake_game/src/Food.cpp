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

Food::Food() : position_({-1, -1}), available_(false) {}

void Food::Generate(int max_x, int max_y) {
  // Create a random device and generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, max_x);
  static std::uniform_int_distribution<> dis_y(0, max_y);
  
  // Generate random position
  position_ = {dis_x(gen), dis_y(gen)};
  available_ = true;
}

std::pair<int, int> Food::Consume() {
  // Store the position before marking as unavailable
  auto pos = position_;
  
  // Mark food as consumed
  available_ = false;
  
  return pos;
}

bool Food::IsAvailable() const {
  return available_;
}

std::pair<int, int> Food::GetPosition() const {
  return position_;
}