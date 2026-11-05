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

Rules::Rules() : current_player_(1), move_count_(0) {
  // Initialize the board to all empty spaces (0)
  for (int i = 0; i < 9; ++i) {
    board_[i] = 0;
  }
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
  // If all positions are filled and there's no winner, it's a draw
  return move_count_ == 9 && !check_win();
}

void Rules::reset() {
  // Reset the board to all empty spaces (0)
  for (int i = 0; i < 9; ++i) {
    board_[i] = 0;
  }
  
  // Reset game state
  current_player_ = 1;
  move_count_ = 0;
}

void Rules::place_mark(const Player& player, int position) {
  // Validate position
  if (position < 0 || position > 8) {
    return;
  }
  
  // If position is already occupied, do nothing
  if (board_[position] != 0) {
    return;
  }
  
  // Place the mark
  board_[position] = current_player_;
  move_count_++;
  
  // Switch to the other player
  current_player_ = (current_player_ == 1) ? 2 : 1;
}