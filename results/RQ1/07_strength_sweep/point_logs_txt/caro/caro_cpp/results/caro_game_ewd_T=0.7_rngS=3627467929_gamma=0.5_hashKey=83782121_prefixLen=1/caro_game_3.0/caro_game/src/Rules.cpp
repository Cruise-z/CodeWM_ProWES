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
#include <algorithm>

// Predefined winning combinations in Tic-Tac-Toe
const std::vector<std::vector<int>> Rules::kWinningCombinations = {
    {0, 1, 2},  // Top row
    {3, 4, 5},  // Middle row
    {6, 7, 8},  // Bottom row
    {0, 3, 6},  // Left column
    {1, 4, 7},  // Middle column
    {2, 5, 8},  // Right column
    {0, 4, 8},  // Diagonal from top-left to bottom-right
    {2, 4, 6}   // Diagonal from top-right to bottom-left
};

// Default constructor
Rules::Rules() {}

// Checks if the given player has won the game
bool Rules::check_win(const std::vector<int>& player_marks, 
                      const std::vector<int>& opponent_marks) const {
  // For each winning combination, check if all positions are in player's marks
  for (const auto& combination : kWinningCombinations) {
    bool found = true;
    for (int position : combination) {
      // Check if this position is marked by the player
      if (std::find(player_marks.begin(), player_marks.end(), position) 
          == player_marks.end()) {
        found = false;
        break;
      }
    }
    if (found) {
      return true;
    }
  }
  return false;
}