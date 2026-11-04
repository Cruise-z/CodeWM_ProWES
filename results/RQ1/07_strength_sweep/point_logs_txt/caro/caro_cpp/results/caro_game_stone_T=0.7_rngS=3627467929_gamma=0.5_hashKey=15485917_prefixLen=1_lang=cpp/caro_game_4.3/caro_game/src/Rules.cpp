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
#include <array>

Rules::Rules() {
  // Default constructor - no initialization needed
}

bool Rules::check_win(const std::array<int, 9>& board) const {
  // Check all possible winning combinations
  // Rows
  if (is_winner(board, board[0]) && board[0] != 0) return true;
  if (is_winner(board, board[3]) && board[3] != 0) return true;
  if (is_winner(board, board[6]) && board[6] != 0) return true;
  
  // Columns
  if (is_winner(board, board[0]) && board[0] != 0) return true;
  if (is_winner(board, board[1]) && board[1] != 0) return true;
  if (is_winner(board, board[2]) && board[2] != 0) return true;
  
  // Diagonals
  if (is_winner(board, board[0]) && board[0] != 0) return true;
  if (is_winner(board, board[4]) && board[4] != 0) return true;
  
  return false;
}

bool Rules::is_winner(const std::array<int, 9>& board, int player_id) const {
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