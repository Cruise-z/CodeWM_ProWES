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
#include <functional>

Food::Food()
    : position_(0, 0),
      is_available_(false),
      rng_(std::random_device{}()),
      dist_x_(0, Map::GetWidth() - 1),
      dist_y_(0, Map::GetHeight() - 1) {
  // Food is initially not available
  is_available_ = false;
}

void Food::Generate() {
  // Generate a new random position within the map bounds
  position_ = Position(dist_x_(rng_), dist_y_(rng_));
  is_available_ = true;
}

void Food::Consume() {
  // Mark food as consumed
  is_available_ = false;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsAvailable() const {
  return is_available_;
}