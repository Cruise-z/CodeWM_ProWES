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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include <array>

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if there is a winner on the board
  // Returns:
  //   true if there is a winning condition, false otherwise
  bool check_win(const std::array<int, 9>& board) const;

 private:
  // Helper method to check if a specific player has won
  // Parameters:
  //   board: The current board state
  //   player: The player ID to check for (1 or 2)
  // Returns:
  //   true if the specified player has won, false otherwise
  bool check_winner(const std::array<int, 9>& board, int player) const;

  // Helper method to check if a line (row, column, or diagonal) has all the same marks
  // Parameters:
  //   board: The current board state
  //   positions: The indices of the three positions to check
  // Returns:
  //   true if all positions have the same non-zero mark, false otherwise
  bool check_line(const std::array<int, 9>& board, 
                  const std::array<int, 3>& positions) const;
};

#endif  // INCLUDE_RULES_H_