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

Player::Player() {
  // Initialize all marks to false (no marks placed)
  for (int i = 0; i < 9; ++i) {
    marks_[i] = false;
  }
}

Player::~Player() = default;

void Player::place_mark(int position) {
  // Validate position is within bounds
  if (position >= 0 && position < 9) {
    marks_[position] = true;
  }
}

bool Player::has_mark_at(int position) const {
  // Validate position is within bounds
  if (position >= 0 && position < 9) {
    return marks_[position];
  }
  return false;
}