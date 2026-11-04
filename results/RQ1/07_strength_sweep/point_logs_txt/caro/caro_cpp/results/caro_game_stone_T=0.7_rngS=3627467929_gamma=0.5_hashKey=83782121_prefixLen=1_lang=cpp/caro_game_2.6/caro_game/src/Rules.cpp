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

Rules::Rules() : winner_(nullptr) {
  // Initialize the board to all empty positions (0)
  std::fill(board_, board_ + 9, 0);
}

Rules::~Rules() = default;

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
  // Check if all positions are filled
  for (int i = 0; i < 9; ++i) {
    if (board_[i] == 0) {
      return false;
    }
  }
  return true;
}

void Rules::reset_game() {
  std::fill(board_, board_ + 9, 0);
  winner_ = nullptr;
}

void Rules::set_winner(const Player* winner) {
  winner_ = winner;
}

const Player* Rules::get_winner() const {
  return winner_;
}

void Rules::mark_position(int position, const Player* player) {
  if (position >= 0 && position < 9) {
    // Determine player number (1 or 2) based on player pointer
    int player_number = (player == nullptr) ? 0 : (player == &player1_ ? 1 : 2);
    board_[position] = player_number;
  }
}