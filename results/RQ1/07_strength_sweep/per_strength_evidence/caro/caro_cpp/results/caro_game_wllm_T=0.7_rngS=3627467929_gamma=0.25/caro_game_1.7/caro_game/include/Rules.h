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

// Forward declarations to avoid circular dependency
class Rules;

#include <vector>
#include <cstdint>

class Rules {
 public:
  // Default constructor
  Rules();

  // Destructor
  ~Rules();

  // Check if there is a winner on the board
  // Parameters:
  //   board: vector representing the current board state
  //          Each element represents a cell (0 = empty, 1 = player1, 2 = player2)
  // Returns:
  //   0 if no winner, 1 if player1 wins, 2 if player2 wins
  uint8_t check_win(const std::vector<uint8_t>& board) const;

 private:
  // Helper method to check if a specific player has won
  // Parameters:
  //   board: vector representing the current board state
  //   player: player number (1 or 2)
  // Returns:
  //   true if the specified player has won, false otherwise
  bool is_winner(const std::vector<uint8_t>& board, uint8_t player) const;

  // Helper method to check horizontal lines
  bool check_horizontal(const std::vector<uint8_t>& board, uint8_t player) const;

  // Helper method to check vertical lines
  bool check_vertical(const std::vector<uint8_t>& board, uint8_t player) const;

  // Helper method to check diagonal lines
  bool check_diagonal(const std::vector<uint8_t>& board, uint8_t player) const;
};

#endif  // INCLUDE_RULES_H_