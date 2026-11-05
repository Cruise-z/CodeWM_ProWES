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

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_win(const std::array<int, 9>& board) const {
  // Check for player 1 win
  if (check_winner(board, 1)) {
    return true;
  }
  
  // Check for player 2 win
  if (check_winner(board, 2)) {
    return true;
  }
  
  return false;
}

bool Rules::check_winner(const std::array<int, 9>& board, int player) const {
  // Define all possible winning lines (rows, columns, diagonals)
  const std::array<std::array<int, 3>, 8> winning_lines = {{
    {{0, 1, 2}},  // Top row
    {{3, 4, 5}},  // Middle row
    {{6, 7, 8}},  // Bottom row
    {{0, 3, 6}},  // Left column
    {{1, 4, 7}},  // Middle column
    {{2, 5, 8}},  // Right column
    {{0, 4, 8}},  // Diagonal top-left to bottom-right
    {{2, 4, 6}}   // Diagonal top-right to bottom-left
  }};
  
  // Check each winning line
  for (const auto& line : winning_lines) {
    if (check_line(board, line)) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_line(const std::array<int, 9>& board, 
                       const std::array<int, 3>& positions) const {
  // Get the marks at the three positions
  int mark1 = board[positions[0]];
  int mark2 = board[positions[1]];
  int mark3 = board[positions[2]];
  
  // Check if all three marks are the same and non-zero
  return (mark1 != 0 && mark1 == mark2 && mark2 == mark3);
}