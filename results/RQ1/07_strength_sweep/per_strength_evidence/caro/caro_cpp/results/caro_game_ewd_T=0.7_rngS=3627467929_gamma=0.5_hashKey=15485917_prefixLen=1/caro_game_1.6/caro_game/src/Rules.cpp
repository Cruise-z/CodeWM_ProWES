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

bool Rules::check_win(const int board[9], int player_id) const {
  // Check all possible winning lines: rows, columns, and diagonals
  return check_line(board, 0, 1, 2, player_id) ||  // Top row
         check_line(board, 3, 4, 5, player_id) ||  // Middle row
         check_line(board, 6, 7, 8, player_id) ||  // Bottom row
         check_line(board, 0, 3, 6, player_id) ||  // Left column
         check_line(board, 1, 4, 7, player_id) ||  // Middle column
         check_line(board, 2, 5, 8, player_id) ||  // Right column
         check_line(board, 0, 4, 8, player_id) ||  // Diagonal \
         check_line(board, 2, 4, 6, player_id);    // Diagonal /
}

bool Rules::check_line(const int board[9], int pos1, int pos2, int pos3, int player_id) const {
  // Check if all three positions in the line belong to the same player
  return (board[pos1] == player_id) && 
         (board[pos2] == player_id) && 
         (board[pos3] == player_id);
}