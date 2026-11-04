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
#include <algorithm>
#include <utility>

Rules::Rules() : board_state_{} {
  // Initialize board to all zeros (empty positions)
  std::fill(board_state_.begin(), board_state_.end(), 0);
}

Rules::~Rules() = default;

bool Rules::check_win() const {
  // Check all possible winning combinations
  // Rows
  if (board_state_[0] != 0 && board_state_[0] == board_state_[1] && board_state_[1] == board_state_[2]) {
    return true;
  }
  if (board_state_[3] != 0 && board_state_[3] == board_state_[4] && board_state_[4] == board_state_[5]) {
    return true;
  }
  if (board_state_[6] != 0 && board_state_[6] == board_state_[7] && board_state_[7] == board_state_[8]) {
    return true;
  }
  
  // Columns
  if (board_state_[0] != 0 && board_state_[0] == board_state_[3] && board_state_[3] == board_state_[6]) {
    return true;
  }
  if (board_state_[1] != 0 && board_state_[1] == board_state_[4] && board_state_[4] == board_state_[7]) {
    return true;
  }
  if (board_state_[2] != 0 && board_state_[2] == board_state_[5] && board_state_[5] == board_state_[8]) {
    return true;
  }
  
  // Diagonals
  if (board_state_[0] != 0 && board_state_[0] == board_state_[4] && board_state_[4] == board_state_[8]) {
    return true;
  }
  if (board_state_[2] != 0 && board_state_[2] == board_state_[4] && board_state_[4] == board_state_[6]) {
    return true;
  }
  
  return false;
}

void Rules::place_mark(int position, int player_id) {
  // Validate inputs
  if (position < 0 || position > 8) {
    return;  // Invalid position
  }
  
  if (player_id != 1 && player_id != 2) {
    return;  // Invalid player ID
  }
  
  // Place the mark if position is empty
  if (board_state_[position] == 0) {
    board_state_[position] = player_id;
  }
}

const std::array<int, 9>& Rules::get_board_state() const {
  return board_state_;
}