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
#include <algorithm>

Rules::Rules() {
  reset_board();
}

Rules::~Rules() = default;

bool Rules::check_win() const {
  // Check all possible winning combinations
  // Rows
  if (board_[0] != 0 && board_[0] == board_[1] && board_[1] == board_[2]) {
    return true;
  }
  if (board_[3] != 0 && board_[3] == board_[4] && board_[4] == board_[5]) {
    return true;
  }
  if (board_[6] != 0 && board_[6] == board_[7] && board_[7] == board_[8]) {
    return true;
  }
  
  // Columns
  if (board_[0] != 0 && board_[0] == board_[3] && board_[3] == board_[6]) {
    return true;
  }
  if (board_[1] != 0 && board_[1] == board_[4] && board_[4] == board_[7]) {
    return true;
  }
  if (board_[2] != 0 && board_[2] == board_[5] && board_[5] == board_[8]) {
    return true;
  }
  
  // Diagonals
  if (board_[0] != 0 && board_[0] == board_[4] && board_[4] == board_[8]) {
    return true;
  }
  if (board_[2] != 0 && board_[2] == board_[4] && board_[4] == board_[6]) {
    return true;
  }
  
  return false;
}

bool Rules::check_draw() const {
  // Check if board is full (no empty positions left)
  return std::all_of(board_, board_ + BOARD_SIZE, [](int cell) {
    return cell != 0;
  });
}

void Rules::place_mark(const Player& player, int position) {
  if (!is_valid_position(position) || !is_empty_position(position)) {
    return;  // Invalid move, do nothing
  }
  
  // Determine which player ID this is (simplified assumption)
  // In a real game, you'd need to track which player is which
  // For now, we'll assume alternating turns and just set the position
  // This is a placeholder implementation
  board_[position] = 1;  // Placeholder: mark as player 1
}

const int* Rules::get_board() const {
  return board_;
}

void Rules::reset_board() {
  std::fill(board_, board_ + BOARD_SIZE, 0);
}

bool Rules::check_winner(int player_id) const {
  // Check rows
  for (int row = 0; row < 3; ++row) {
    if (board_[row * 3] == player_id && 
        board_[row * 3 + 1] == player_id && 
        board_[row * 3 + 2] == player_id) {
      return true;
    }
  }
  
  // Check columns
  for (int col = 0; col < 3; ++col) {
    if (board_[col] == player_id && 
        board_[col + 3] == player_id && 
        board_[col + 6] == player_id) {
      return true;
    }
  }
  
  // Check diagonals
  if (board_[0] == player_id && board_[4] == player_id && board_[8] == player_id) {
    return true;
  }
  if (board_[2] == player_id && board_[4] == player_id && board_[6] == player_id) {
    return true;
  }
  
  return false;
}

bool Rules::is_valid_position(int position) const {
  return position >= 0 && position < BOARD_SIZE;
}

bool Rules::is_empty_position(int position) const {
  return board_[position] == 0;
}