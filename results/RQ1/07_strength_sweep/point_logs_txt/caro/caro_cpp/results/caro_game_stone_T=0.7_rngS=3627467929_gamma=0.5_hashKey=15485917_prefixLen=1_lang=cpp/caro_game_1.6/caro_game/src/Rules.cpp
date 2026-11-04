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

// Define the winning combinations as static constant data
const std::array<std::array<int, 3>, 8> Rules::kWinningCombinations = {{
    {{0, 1, 2}},  // Top row
    {{3, 4, 5}},  // Middle row
    {{6, 7, 8}},  // Bottom row
    {{0, 3, 6}},  // Left column
    {{1, 4, 7}},  // Middle column
    {{2, 5, 8}},  // Right column
    {{0, 4, 8}},  // Diagonal top-left to bottom-right
    {{2, 4, 6}}   // Diagonal top-right to bottom-left
}};

Rules::Rules() {
  // Default constructor - no initialization needed
}

bool Rules::check_win(const std::array<int, 9>& board) const {
  // Iterate through all possible winning combinations
  for (const auto& combination : kWinningCombinations) {
    // Get the values at the three positions in this combination
    int first = board[combination[0]];
    int second = board[combination[1]];
    int third = board[combination[2]];
    
    // Check if all three positions have the same non-zero value
    // (meaning a player has marked all three positions)
    if (first != 0 && first == second && second == third) {
      return true;
    }
  }
  
  // No winning combination found
  return false;
}