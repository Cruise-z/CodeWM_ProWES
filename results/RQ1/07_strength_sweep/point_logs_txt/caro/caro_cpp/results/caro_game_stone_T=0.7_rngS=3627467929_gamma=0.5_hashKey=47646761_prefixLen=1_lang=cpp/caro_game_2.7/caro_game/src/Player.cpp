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

Player::Player() = default;

Player::~Player() = default;

void Player::place_mark(std::int32_t position) {
  // Validate position is within valid range [0, 8]
  if (position >= 0 && position <= 8) {
    positions_.push_back(position);
  }
}

const std::vector<std::int32_t>& Player::get_positions() const {
  return positions_;
}