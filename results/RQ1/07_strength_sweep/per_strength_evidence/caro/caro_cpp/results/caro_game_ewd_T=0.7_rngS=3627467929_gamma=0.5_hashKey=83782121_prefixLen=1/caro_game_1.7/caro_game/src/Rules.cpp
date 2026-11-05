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
#include <cstring>

Rules::Rules() : current_player_(1) {
  // Initialize the board to all zeros (empty positions)
  std::memset(board_, 0, sizeof(board_));
}

Rules::~Rules() {
  // Default destructor
}

bool Rules::check_win() const {
  // Check rows
  for (int i = 0; i < 9; i += 3) {
    if (board_[i] != 0 && board_[i] == board_[i+1] && board_[i] == board_[i+2]) {
      return true;
    }
  }

  // Check columns
  for (int i = 0; i < 3; ++i) {
    if (board_[i] != 0 && board_[i] == board_[i+3] && board_[i] == board_[i+6]) {
      return true;
    }
  }

  // Check diagonals
  if (board_[0] != 0 && board_[0] == board_[4] && board_[0] == board_[8]) {
    return true;
  }
  if (board_[2] != 0 && board_[2] == board_[4] && board_[2] == board_[6]) {
    return true;
  }

  return false;
}

bool Rules::check_draw() const {
  // Check if the board is full (no empty positions left)
  return std::none_of(board_, board_ + 9, [](int cell) { return cell == 0; });
}

void Rules::place_mark(const Player& player, int position) {
  // Validate position
  if (position < 0 || position > 8) {
    return;
  }

  // Place mark only if position is empty
  if (board_[position] == 0) {
    board_[position] = current_player_;
    // Switch player turn
    current_player_ = (current_player_ == 1) ? 2 : 1;
  }
}

const int* Rules::get_board() const {
  return board_;
}

void Rules::reset_board() {
  std::memset(board_, 0, sizeof(board_));
  current_player_ = 1;
}