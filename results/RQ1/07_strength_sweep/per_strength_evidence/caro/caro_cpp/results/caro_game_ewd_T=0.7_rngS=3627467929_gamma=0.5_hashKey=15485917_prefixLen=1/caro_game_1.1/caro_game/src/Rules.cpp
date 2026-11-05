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

Rules::Rules() {}

bool Rules::check_win(const std::vector<int>& board) const {
  // Check for wins for both players
  return check_winner(board, 1) || check_winner(board, 2);
}

bool Rules::check_winner(const std::vector<int>& board, int player_id) const {
  // Check rows
  for (int i = 0; i < 9; i += 3) {
    if (board[i] == player_id && board[i+1] == player_id && board[i+2] == player_id) {
      return true;
    }
  }

  // Check columns
  for (int i = 0; i < 3; ++i) {
    if (board[i] == player_id && board[i+3] == player_id && board[i+6] == player_id) {
      return true;
    }
  }

  // Check diagonals
  if (board[0] == player_id && board[4] == player_id && board[8] == player_id) {
    return true;
  }
  if (board[2] == player_id && board[4] == player_id && board[6] == player_id) {
    return true;
  }

  return false;
}