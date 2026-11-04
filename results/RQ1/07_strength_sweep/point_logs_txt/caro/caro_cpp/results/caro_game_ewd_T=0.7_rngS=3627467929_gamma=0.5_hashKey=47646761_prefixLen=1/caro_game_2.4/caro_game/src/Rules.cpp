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

Rules::Rules() {
  initialize_board();
}

Rules::~Rules() = default;

void Rules::initialize_board() {
  // Initialize the board to all empty positions (0 represents empty)
  for (int i = 0; i < kBoardSize; ++i) {
    board_[i] = 0;
  }
}

bool Rules::check_win() const {
  // Check rows
  for (int i = 0; i < kBoardSize; i += 3) {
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

  // No win condition found
  return false;
}