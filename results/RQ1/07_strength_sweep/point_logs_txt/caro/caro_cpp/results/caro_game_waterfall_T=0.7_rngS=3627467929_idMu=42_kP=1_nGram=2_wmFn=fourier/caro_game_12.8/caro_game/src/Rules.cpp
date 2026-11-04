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

bool Rules::check_win(const std::vector<int>& board) const {
  // Check rows
  for (int i = 0; i < 9; i += 3) {
    if (board[i] != 0 && board[i] == board[i+1] && board[i] == board[i+2]) {
      return true;
    }
  }

  // Check columns
  for (int i = 0; i < 3; ++i) {
    if (board[i] != 0 && board[i] == board[i+3] && board[i] == board[i+6]) {
      return true;
    }
  }

  // Check diagonals
  if (board[0] != 0 && board[0] == board[4] && board[0] == board[8]) {
    return true;
  }
  if (board[2] != 0 && board[2] == board[4] && board[2] == board[6]) {
    return true;
  }

  return false;
}