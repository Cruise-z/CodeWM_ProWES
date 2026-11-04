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

Food::Food() : position_(-1, -1), active_(false) {
  // Initialize food as inactive at invalid position
}

void Food::generate(int x, int y) {
  position_ = std::make_pair(x, y);
  active_ = true;
}

bool Food::consume() {
  if (active_) {
    // Mark food as inactive
    active_ = false;
    // Set position to invalid coordinates
    position_ = std::make_pair(-1, -1);
    return true;
  }
  return false;
}

std::pair<int, int> Food::get_position() const {
  return position_;
}