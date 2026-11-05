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

#include <vector>

class Rules {
 public:
  // Default constructor
  Rules();

  // Check if the specified player has won the game
  // Parameters:
  //   board: A 3x3 grid representing the current game state
  //   player: The player ID (1 for X, 2 for O) to check for a win
  // Returns:
  //   true if the specified player has won, false otherwise
  bool check_win(const std::vector<std::vector<int>>& board, int player) const;

 private:
  // Helper function to check if a player has won horizontally
  bool check_horizontal(const std::vector<std::vector<int>>& board, int player) const;

  // Helper function to check if a player has won vertically
  bool check_vertical(const std::vector<std::vector<int>>& board, int player) const;

  // Helper function to check if a player has won diagonally
  bool check_diagonal(const std::vector<std::vector<int>>& board, int player) const;
};

#endif  // INCLUDE_RULES_H_