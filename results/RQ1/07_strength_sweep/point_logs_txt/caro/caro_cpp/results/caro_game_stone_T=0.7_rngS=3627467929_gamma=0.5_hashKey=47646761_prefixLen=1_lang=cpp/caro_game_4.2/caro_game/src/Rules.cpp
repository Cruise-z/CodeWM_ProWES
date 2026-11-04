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

#include "Rules.h"
#include "Player.h"

Rules::Rules() {
  // Initialize all board positions to false (empty)
  for (int i = 0; i < 9; ++i) {
    board_[i] = false;
  }
}

Rules::~Rules() = default;

bool Rules::check_win(const Player& player) const {
  // Check all possible winning combinations
  // Rows
  if (player.has_mark_at(0) && player.has_mark_at(1) && player.has_mark_at(2)) {
    return true;
  }
  if (player.has_mark_at(3) && player.has_mark_at(4) && player.has_mark_at(5)) {
    return true;
  }
  if (player.has_mark_at(6) && player.has_mark_at(7) && player.has_mark_at(8)) {
    return true;
  }
  
  // Columns
  if (player.has_mark_at(0) && player.has_mark_at(3) && player.has_mark_at(6)) {
    return true;
  }
  if (player.has_mark_at(1) && player.has_mark_at(4) && player.has_mark_at(7)) {
    return true;
  }
  if (player.has_mark_at(2) && player.has_mark_at(5) && player.has_mark_at(8)) {
    return true;
  }
  
  // Diagonals
  if (player.has_mark_at(0) && player.has_mark_at(4) && player.has_mark_at(8)) {
    return true;
  }
  if (player.has_mark_at(2) && player.has_mark_at(4) && player.has_mark_at(6)) {
    return true;
  }
  
  return false;
}

bool Rules::check_draw() const {
  // Check if all positions are filled (board is full)
  for (int i = 0; i < 9; ++i) {
    if (!board_[i]) {
      return false;
    }
  }
  return true;
}