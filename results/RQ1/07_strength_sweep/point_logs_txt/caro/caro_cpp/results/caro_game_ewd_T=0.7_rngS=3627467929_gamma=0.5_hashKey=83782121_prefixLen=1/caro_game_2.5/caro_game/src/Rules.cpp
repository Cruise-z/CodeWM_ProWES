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
#include <vector>

// Checks if there is a winner on the board
// Parameters:
//   board: a 3x3 grid representing the current game state
// Returns:
//   true if there is a winner, false otherwise
bool Rules::check_win(const std::vector<std::vector<int>>& board) const {
  // Check rows for a win
  for (int i = 0; i < 3; ++i) {
    if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
      return true;
    }
  }

  // Check columns for a win
  for (int j = 0; j < 3; ++j) {
    if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
      return true;
    }
  }

  // Check main diagonal for a win
  if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
    return true;
  }

  // Check anti-diagonal for a win
  if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
    return true;
  }

  // No winner found
  return false;
}