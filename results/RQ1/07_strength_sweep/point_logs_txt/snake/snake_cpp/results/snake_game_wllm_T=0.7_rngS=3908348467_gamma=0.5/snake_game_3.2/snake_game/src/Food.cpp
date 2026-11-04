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
#include <algorithm>
#include <stdexcept>

Food::Food()
    : position_{-1, -1},  // Initialize to invalid position
      rng_{std::random_device{}()},
      dist_{0, 100} {}  // Random distribution for positioning

void Food::Generate(Position position) {
  position_ = position;
}

bool Food::Consume() {
  // Mark food as consumed by setting it to an invalid position
  position_ = Position{-1, -1};
  return true;
}

Position Food::GetPosition() const {
  return position_;
}