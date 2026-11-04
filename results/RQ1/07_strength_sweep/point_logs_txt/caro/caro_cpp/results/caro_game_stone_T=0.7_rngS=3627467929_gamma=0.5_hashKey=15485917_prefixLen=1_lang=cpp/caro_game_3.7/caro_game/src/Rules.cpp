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
  // Default constructor - initialize rules with default values
}

bool Rules::check_win(const std::array<std::array<int, 3>, 3>& board) const {
  // Check rows
  for (int i = 0; i < 3; ++i) {
    if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
      return true;
    }
  }

  // Check columns
  for (int j = 0; j < 3; ++j) {
    if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
      return true;
    }
  }

  // Check diagonals
  if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
    return true;
  }
  if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
    return true;
  }

  // No winner found
  return false;
}

bool Rules::is_winner(const std::array<std::array<int, 3>, 3>& board, int player_id) const {
  // Check rows
  for (int i = 0; i < 3; ++i) {
    if (board[i][0] == player_id && board[i][1] == player_id && board[i][2] == player_id) {
      return true;
    }
  }

  // Check columns
  for (int j = 0; j < 3; ++j) {
    if (board[0][j] == player_id && board[1][j] == player_id && board[2][j] == player_id) {
      return true;
    }
  }

  // Check diagonals
  if (board[0][0] == player_id && board[1][1] == player_id && board[2][2] == player_id) {
    return true;
  }
  if (board[0][2] == player_id && board[1][1] == player_id && board[2][0] == player_id) {
    return true;
  }

  // Player does not have a winning combination
  return false;
}