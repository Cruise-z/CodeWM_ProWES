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
  // Constructor intentionally left empty as no initialization is needed
  // All members are constexpr and don't require runtime initialization
}

bool Rules::check_win(const std::array<int, 9>& board) const {
  // Check each winning combination
  for (const auto& combo : kWinningCombinations) {
    // Get the values at the three positions in the combo
    int pos0 = board[combo[0]];
    int pos1 = board[combo[1]];
    int pos2 = board[combo[2]];
    
    // If all three positions are marked by the same player (non-zero),
    // then there's a winner
    if (pos0 != 0 && pos0 == pos1 && pos1 == pos2) {
      return true;
    }
  }
  
  // No winning combination found
  return false;
}