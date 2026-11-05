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

Food::Food() : present_(false) {}

std::pair<int, int> Food::Generate(int width, int height) {
  // If food is already present, return its position
  if (present_) {
    return position_;
  }

  // Generate random position within boundaries
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, width - 1);
  std::uniform_int_distribution<> dis_y(0, height - 1);
  
  position_ = std::make_pair(dis_x(gen), dis_y(gen));
  present_ = true;
  
  return position_;
}

bool Food::Consume() {
  if (present_) {
    present_ = false;
    return true;
  }
  return false;
}

bool Food::IsPresent() const {
  return present_;
}