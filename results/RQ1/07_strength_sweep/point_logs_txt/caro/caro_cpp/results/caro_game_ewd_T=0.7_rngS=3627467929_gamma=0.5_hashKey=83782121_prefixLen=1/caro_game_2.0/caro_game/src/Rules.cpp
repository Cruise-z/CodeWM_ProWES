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

Rules::Rules() : current_player_(1) {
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
  // Check if all positions are filled and there's no winner
  for (int i = 0; i < 9; ++i) {
    if (board_[i] == 0) {
      return false;  // There's an empty position, so game is not a draw
    }
  }
  return !check_win();  // Game is a draw if board is full and no one has won
}

void Rules::reset_game() {
  std::fill(board_, board_ + 9, 0);
  current_player_ = 1;
}

void Rules::set_current_player(const Player& player) {
  // In a real implementation, this might involve validating the player
  // For now, we'll just set the current player based on the player's ID
  // Since we don't have player IDs in the current design, we'll assume
  // that the caller knows what they're doing
  // This method could be extended to actually validate the player if needed
}

const Player& Rules::get_current_player() const {
  // This method currently doesn't do much since we don't have
  // a way to identify which player is the current one
  // It's included to match the interface requirements
  // In a more complete implementation, this would return a reference to
  // the actual current player object
  static Player dummy_player;  // Return a dummy player for now
  return dummy_player;
}

bool Rules::place_mark(int position, const Player& player) {
  // Validate position range
  if (position < 0 || position > 8) {
    return false;
  }
  
  // Check if position is already occupied
  if (board_[position] != 0) {
    return false;
  }
  
  // Place the mark
  board_[position] = current_player_;
  
  // Switch to the other player
  current_player_ = (current_player_ == 1) ? 2 : 1;
  
  return true;
}