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
    : position_{0, 0},
      consumed_(true),  // Initially consumed
      rng_(std::random_device{}()),
      dist_x_(0, 100),  // Default range, will be adjusted by map
      dist_y_(0, 100) {
}

void Food::Generate() {
  // Generate a new random position for the food
  position_.x = dist_x_(rng_);
  position_.y = dist_y_(rng_);
  consumed_ = false;
}

void Food::Consume() {
  // Mark food as consumed (remove it from the game)
  consumed_ = true;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}