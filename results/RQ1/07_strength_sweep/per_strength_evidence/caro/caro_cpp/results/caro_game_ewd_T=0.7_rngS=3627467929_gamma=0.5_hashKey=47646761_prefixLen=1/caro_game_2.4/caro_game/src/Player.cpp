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

#include "Player.h"
#include <cassert>

Player::Player() : mark_count_(0) {
  // Initialize the marks array to zero
  for (int i = 0; i < kMaxPositions; ++i) {
    marks_[i] = 0;
  }
}

Player::~Player() = default;

void Player::place_mark(int position) {
  // Validate the position is within the valid range
  assert(position >= 0 && position < kMaxPositions);
  
  // Store the position of the mark
  marks_[mark_count_] = position;
  mark_count_++;
}