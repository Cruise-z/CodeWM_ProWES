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
  // Default constructor - no additional initialization needed
}

bool Rules::check_win(const std::array<std::array<int, 3>, 3>& board) const {
  // Check for win conditions for both players (1 and 2)
  return check_horizontal_win(board, 1) || 
         check_horizontal_win(board, 2) ||
         check_vertical_win(board, 1) || 
         check_vertical_win(board, 2) ||
         check_diagonal_win(board, 1) || 
         check_diagonal_win(board, 2);
}

bool Rules::check_horizontal_win(const std::array<std::array<int, 3>, 3>& board, int player) const {
  // Check each row for a win
  for (int i = 0; i < 3; ++i) {
    if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
      return true;
    }
  }
  return false;
}

bool Rules::check_vertical_win(const std::array<std::array<int, 3>, 3>& board, int player) const {
  // Check each column for a win
  for (int i = 0; i < 3; ++i) {
    if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
      return true;
    }
  }
  return false;
}

bool Rules::check_diagonal_win(const std::array<std::array<int, 3>, 3>& board, int player) const {
  // Check main diagonal (top-left to bottom-right)
  if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
    return true;
  }
  
  // Check anti-diagonal (top-right to bottom-left)
  if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
    return true;
  }
  
  return false;
}