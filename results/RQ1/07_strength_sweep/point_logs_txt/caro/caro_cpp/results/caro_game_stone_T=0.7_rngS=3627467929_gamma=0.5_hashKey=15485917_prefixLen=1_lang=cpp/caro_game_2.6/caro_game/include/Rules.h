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

  // Check if there is a winner on the board
  // Parameters:
  //   board: 3x3 array representing the current board state
  // Returns:
  //   true if there is a winner, false otherwise
  bool check_win(const std::array<std::array<int, 3>, 3>& board) const;

 private:
  // Helper method to check if a player has won horizontally
  bool check_horizontal_win(const std::array<std::array<int, 3>, 3>& board, int player) const;

  // Helper method to check if a player has won vertically
  bool check_vertical_win(const std::array<std::array<int, 3>, 3>& board, int player) const;

  // Helper method to check if a player has won diagonally
  bool check_diagonal_win(const std::array<std::array<int, 3>, 3>& board, int player) const;
};

#endif  // INCLUDE_RULES_H_